package com.krish.product_management.repository;


import com.krish.product_management.entity.Role;
import com.krish.product_management.enums.RoleType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {

    Optional<Role> findByName(RoleType name);

}
