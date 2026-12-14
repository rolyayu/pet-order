package org.rolyayu.stockservice.domain.dictionaries;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.Immutable;
import org.rolyayu.stockservice.domain.ProductQuantityType;

@Entity
@Getter
@Immutable
@Table(name = "quantity_types_dict")
public class QuantityTypes {
    @Id
    @Enumerated(EnumType.STRING)
    private ProductQuantityType type;

    @ColumnDefault(value = "true")
    @Column(name = "integer_only", nullable = false)
    private boolean integerOnly;
}
