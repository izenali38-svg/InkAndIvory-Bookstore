package com.inkivory.store.repository;
import com.inkivory.store.entity.Purchase;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import jakarta.persistence.LockModeType;
import java.util.*;
public interface PurchaseRepository extends JpaRepository<Purchase,Long> { List<Purchase> findByUserEmailOrderByCreatedAtDesc(String email); }
