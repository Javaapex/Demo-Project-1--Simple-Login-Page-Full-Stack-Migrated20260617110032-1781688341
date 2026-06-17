package com.example.demoproject1loginpage;

/**
 * Migrated to Java 21 by Java Migration Accelerator
 * Original location: UserRepository.java
 * Package: com.example.demoproject1loginpage
 */


import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demoproject1loginpage.domain.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
    void deleteUserByUsername(String username);
}