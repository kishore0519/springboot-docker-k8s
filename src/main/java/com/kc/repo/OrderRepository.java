package com.kc.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kc.entity.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order, Integer> {

}
