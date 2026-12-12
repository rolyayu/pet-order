package org.rolyayu.orderservice.domain;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Embeddable
public class OrderGood {
    private String art;

    private BigDecimal quantity;
}