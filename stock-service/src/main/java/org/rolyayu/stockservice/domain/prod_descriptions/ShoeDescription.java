package org.rolyayu.stockservice.domain.prod_descriptions;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;
import org.rolyayu.stockservice.domain.ProductBaseDescription;

@Entity
@Getter
@Setter
public class ShoeDescription extends ProductBaseDescription {
    @Column(name = "color", nullable = false)
    private String color;

    @Column(name = "size", nullable = false)
    private double size;

    @Column(name = "mat_upper", nullable = false)
    private String matUpper;

    @Column(name = "fullness", nullable = false)
    private String fullness;
}
