package com.ccsw.ludoteca_2_backend.role;

import com.ccsw.ludoteca_2_backend.role.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {

    Optional<Role> findByName(String name);
}