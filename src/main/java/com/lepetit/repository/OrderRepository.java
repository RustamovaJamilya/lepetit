package com.lepetit.repository;

import com.lepetit.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByOrderByCreatedAtDesc();
}
