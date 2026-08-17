package com.het.order.service.repo;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.het.order.service.model.Order;

@Repository
public interface OrderRepository extends CrudRepository<Order, String> {
}
