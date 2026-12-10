package org.rolyayu.orderservice.repo;

import org.rolyayu.orderservice.domain.Order;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends CrudRepository<Order, String> {
    List<Order> findAllByUserEmail(String userEmail);
}
