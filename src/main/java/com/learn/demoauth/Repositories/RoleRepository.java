package com.learn.demoauth.Repositories;

import com.learn.demoauth.Entities.ERole;
import com.learn.demoauth.Entities.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(ERole name);
}