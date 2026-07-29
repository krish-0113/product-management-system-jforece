package com.krish.product_management.repository;

import com.krish.product_management.entity.Cart;
import com.krish.product_management.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order,Long> {

}
