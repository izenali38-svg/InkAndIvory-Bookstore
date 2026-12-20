package com.inkivory.store.repository;
import com.inkivory.store.entity.UserAccount;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import jakarta.persistence.LockModeType;
import java.util.*;
public interface UserRepository extends JpaRepository<UserAccount,Long> { Optional<UserAccount> findByEmail(String email); }
