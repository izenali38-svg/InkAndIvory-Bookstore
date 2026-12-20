package com.inkivory.store.repository;
import com.inkivory.store.entity.Question;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import jakarta.persistence.LockModeType;
import java.util.*;
public interface QuestionRepository extends JpaRepository<Question,Long> { List<Question> findByProductIdOrderByCreatedAtDesc(Long productId);
 List<Question> findAllByOrderByCreatedAtDesc(); }
