package org.rolyayu.stockservice.domain.prod_descriptions;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;
import org.rolyayu.stockservice.domain.ProductBaseDescription;

@Entity
@Getter
@Setter
public class ShoeDescription extends ProductBaseDescription {
    private String color;

    private double size;

    private String matUpper;

    private String fullness;
}
