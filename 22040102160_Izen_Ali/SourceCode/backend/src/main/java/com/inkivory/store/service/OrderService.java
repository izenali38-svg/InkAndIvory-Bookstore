package com.inkivory.store.service;
import com.inkivory.store.dto.ApiDtos.*;
import com.inkivory.store.entity.*;
import com.inkivory.store.repository.*;
import com.inkivory.store.exception.ApiException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;
import java.time.Instant;
import java.math.BigDecimal;
@Service
public class OrderService {
 private final UserRepository users;private final ProductRepository products;private final PurchaseRepository orders;
 public OrderService(UserRepository users,ProductRepository products,PurchaseRepository orders){this.users=users;this.products=products;this.orders=orders;}
 @Transactional public OrderView buy(String email,Checkout in){
  var order=new Purchase();order.user=users.findByEmail(email).orElseThrow(()->ApiException.missing("User"));order.createdAt=Instant.now();order.total=BigDecimal.ZERO;
  // Merge duplicate items and lock in increasing ID order to avoid deadlocks.
  Map<Long,Integer> quantities=new TreeMap<>();for(var line:in.items())quantities.merge(line.productId(),line.quantity(),Integer::sum);
  for(var entry:quantities.entrySet()){
   var p=products.lockById(entry.getKey()).orElseThrow(()->ApiException.missing("Product"));int qty=entry.getValue();
   if(qty>100)throw ApiException.bad("Maximum 100 units per product");
   if(qty>p.stock)throw ApiException.conflict("Not enough stock for "+p.name);
   p.stock-=qty;var item=new OrderItem();item.purchase=order;item.product=p;item.productName=p.name;item.unitPrice=p.price;item.quantity=qty;order.items.add(item);
   order.total=order.total.add(p.price.multiply(BigDecimal.valueOf(qty)));
  }
  if(order.total.compareTo(new BigDecimal("999999999999.99"))>0)throw ApiException.bad("Order total is too high");
  return view(orders.save(order));
 }
 @Transactional(readOnly=true) public List<OrderView> history(String email){return orders.findByUserEmailOrderByCreatedAtDesc(email).stream().map(OrderService::view).toList();}
 private static OrderView view(Purchase o){return new OrderView(o.id,o.createdAt,o.total,o.items.stream().map(i->new ItemView(i.product.getId(),i.productName,i.unitPrice,i.quantity)).toList());}
}
