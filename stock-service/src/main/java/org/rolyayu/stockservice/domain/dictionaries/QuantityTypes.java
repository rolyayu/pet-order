package org.rolyayu.stockservice.domain.dictionaries;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.ColumnDefault;
import org.rolyayu.stockservice.domain.ProductQuantityType;

@Entity
@Table(name = "quantity_types_dict")
public class QuantityTypes {
    @Id
    @Enumerated(EnumType.STRING)
    private ProductQuantityType type;

    @ColumnDefault(value = "false")
    @Column(name = "doubleAllowed", nullable = false)
    private boolean doubleAllowed;
}
