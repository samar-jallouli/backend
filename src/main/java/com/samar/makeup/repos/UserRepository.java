package com.samar.makeup.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import com.samar.makeup.entities.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}