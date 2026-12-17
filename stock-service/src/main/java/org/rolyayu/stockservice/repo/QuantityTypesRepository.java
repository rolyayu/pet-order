package org.rolyayu.stockservice.repo;

import jakarta.persistence.QueryHint;
import org.hibernate.jpa.AvailableHints;
import org.rolyayu.stockservice.domain.ProductQuantityType;
import org.rolyayu.stockservice.domain.dictionaries.QuantityTypes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.QueryHints;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuantityTypesRepository extends JpaRepository<QuantityTypes, ProductQuantityType> {
    @Override
    @QueryHints(@QueryHint(name = AvailableHints.HINT_CACHEABLE, value = "true"))
    List<QuantityTypes> findAll();
}
