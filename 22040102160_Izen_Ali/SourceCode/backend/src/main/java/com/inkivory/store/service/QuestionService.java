package com.inkivory.store.service;
import com.inkivory.store.dto.ApiDtos.*;
import com.inkivory.store.entity.Question;
import com.inkivory.store.repository.*;
import com.inkivory.store.exception.ApiException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.Instant;
import java.util.List;
@Service
public class QuestionService {
 private final QuestionRepository questions;private final ProductRepository products;private final UserRepository users;
 public QuestionService(QuestionRepository questions,ProductRepository products,UserRepository users){this.questions=questions;this.products=products;this.users=users;}
 @Transactional(readOnly=true) public List<QuestionView> forProduct(Long id){if(!products.existsById(id))throw ApiException.missing("Product");return questions.findByProductIdOrderByCreatedAtDesc(id).stream().map(QuestionService::view).toList();}
 @Transactional(readOnly=true) public List<QuestionView> all(){return questions.findAllByOrderByCreatedAtDesc().stream().map(QuestionService::view).toList();}
 @Transactional public QuestionView ask(String email,Long id,QuestionInput in){var q=new Question();q.product=products.findById(id).orElseThrow(()->ApiException.missing("Product"));q.user=users.findByEmail(email).orElseThrow(()->ApiException.missing("User"));q.message=in.message().trim();q.createdAt=Instant.now();return view(questions.save(q));}
 @Transactional public QuestionView answer(Long id,AnswerInput in){var q=questions.findById(id).orElseThrow(()->ApiException.missing("Question"));q.answer=in.answer().trim();q.answeredAt=Instant.now();return view(q);}
 private static QuestionView view(Question q){return new QuestionView(q.id,q.product.getId(),q.product.getName(),q.user.getName(),q.message,q.answer,q.createdAt,q.answeredAt);}
}
