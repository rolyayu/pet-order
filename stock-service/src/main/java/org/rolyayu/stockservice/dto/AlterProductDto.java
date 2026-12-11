package org.rolyayu.stockservice.dto;

import jakarta.validation.constraints.Min;
import org.hibernate.validator.constraints.Length;
import org.rolyayu.stockservice.domain.ProductQuantityType;

import java.math.BigDecimal;

public record AlterProductDto (@Length(min = 3, message = "Art should be at least 3 letters long") String art,
                               ProductQuantityType quantityType,
                               @Min(0) BigDecimal quantity,
                               ProductBaseDescDto desc) {
}