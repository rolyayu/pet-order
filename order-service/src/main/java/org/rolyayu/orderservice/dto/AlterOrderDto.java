package org.rolyayu.orderservice.dto;

import jakarta.validation.constraints.Min;
import lombok.Getter;
import org.hibernate.validator.constraints.Length;

import java.math.BigDecimal;
import java.util.List;

@Getter
public class AlterOrderDto {
    private List<Good> goods;

    @Getter
    public static class Good {
        @Length(min = 3, max = 1000, message = "Art length should be within 3 and 1000 letters")
        private String art;
        @Min(value = 0, message = "Quantity should be at least 0")
        private BigDecimal quantity;
    }
}
