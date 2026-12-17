package org.rolyayu.stockservice.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.SequenceGenerator;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

@Entity
@Getter(AccessLevel.PUBLIC)
@Setter(AccessLevel.PUBLIC)
@Inheritance(strategy = InheritanceType.JOINED)
@Cache(region = "PRODUCTS_DESCRIPTION", usage = CacheConcurrencyStrategy.NONSTRICT_READ_WRITE)
public abstract class ProductBaseDescription {

    @Id
    @SequenceGenerator(name = "desc_seq", sequenceName = "product_base_description_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "desc_seq")
    private Long id;

    @Column(nullable = false, name = "display_name")
    private String displayName;

    @Column(nullable = false, name = "description")
    private String productDescription;
}
