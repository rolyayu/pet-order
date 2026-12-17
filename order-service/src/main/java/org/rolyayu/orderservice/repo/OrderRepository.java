package org.rolyayu.orderservice.repo;

import jakarta.persistence.QueryHint;
import org.hibernate.jpa.AvailableHints;
import org.rolyayu.orderservice.domain.Order;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.QueryHints;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends CrudRepository<Order, String> {
    @EntityGraph(attributePaths = "goods", type = EntityGraph.EntityGraphType.LOAD)
    @QueryHints(@QueryHint(name = AvailableHints.HINT_CACHEABLE, value = "true"))
    List<Order> findAllByUserEmail(String userEmail);
}
