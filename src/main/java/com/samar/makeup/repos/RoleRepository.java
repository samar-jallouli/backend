package com.samar.makeup.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import com.samar.makeup.entities.Role;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Role findByRole(String role);
}