package org.rolyayu.stockservice.repo;

import org.rolyayu.stockservice.domain.ProductQuantityType;
import org.rolyayu.stockservice.domain.dictionaries.QuantityTypes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuantityTypesRepository extends JpaRepository<QuantityTypes, ProductQuantityType> {
}
