package com.taskflow.api.repo;

import com.taskflow.api.entity.Role;
import com.taskflow.api.enums.RoleType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(RoleType name);
}
