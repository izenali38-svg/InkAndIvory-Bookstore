package com.inkivory.store.service;
import com.inkivory.store.dto.ApiDtos.*;
import com.inkivory.store.entity.Product;
import com.inkivory.store.repository.ProductRepository;
import com.inkivory.store.exception.ApiException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
@Service
public class ProductService {
 private final ProductRepository products;
 public ProductService(ProductRepository products){this.products=products;}
 @Transactional(readOnly=true) public List<ProductView> list(){return products.findAllByOrderByIdAsc().stream().map(ProductService::view).toList();}
 @Transactional public ProductView add(ProductInput in){var p=new Product();p.name=in.name().trim();p.description=in.description().trim();p.category=in.category().trim();p.price=in.price();p.stock=in.stock();p.color=in.color();return view(products.save(p));}
 @Transactional public ProductView stock(Long id,StockInput in){var p=products.lockById(id).orElseThrow(()->ApiException.missing("Product"));p.stock=in.stock();return view(p);}
 public static ProductView view(Product p){return new ProductView(p.id,p.name,p.description,p.category,p.price,p.stock,p.color);}
}
