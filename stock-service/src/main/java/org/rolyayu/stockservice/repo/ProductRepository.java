package org.rolyayu.stockservice.repo;

import jakarta.persistence.QueryHint;
import org.hibernate.jpa.AvailableHints;
import org.rolyayu.stockservice.domain.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.QueryHints;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;

@Repository
public interface ProductRepository extends JpaRepository<Product,String> {
    @Modifying
    @Query("update Product p set p.quantity = p.quantity - :quantity where p.art = :art and p.quantity >= :quantity " +
            " and p.quantityType in (select qt.type from QuantityTypes qt )")
    int reserve(@Param("art") String art, @Param("quantity") BigDecimal quantity);

    @Override
    @QueryHints(@QueryHint(name = AvailableHints.HINT_CACHEABLE, value = "true"))
    @EntityGraph(attributePaths = "productDesc")
    Page<Product> findAll(Pageable pageable);
}
