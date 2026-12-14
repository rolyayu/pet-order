package org.rolyayu.stockservice.domain;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.Generated;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Setter
@Getter
@Table(name = "products")
public class Product {
    @Id
    @EqualsAndHashCode.Include
    private String art;

    @CreationTimestamp
    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Generated
    @ColumnDefault("0.0")
    private BigDecimal quantity;

    @Enumerated(EnumType.STRING)
    @Column(name = "quantity_type")
    private ProductQuantityType quantityType;

    @Setter(AccessLevel.PRIVATE)
    @OneToOne(cascade = {CascadeType.REMOVE, CascadeType.MERGE, CascadeType.REFRESH})
    @JoinColumn(name = "product_desc_id", referencedColumnName = "id",nullable = false)
    private ProductBaseDescription productDesc;

    public void setDescription(ProductBaseDescription description) {
        this.setProductDesc(description);
        description.setProduct(this);
    }
}
