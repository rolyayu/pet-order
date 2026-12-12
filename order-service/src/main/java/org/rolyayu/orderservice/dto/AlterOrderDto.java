package org.rolyayu.orderservice.dto;

import lombok.Getter;

import java.math.BigDecimal;
import java.util.List;

@Getter
public class AlterOrderDto {
    private List<Good> goods;

    @Getter
    public static class Good {
        private String art;
        private BigDecimal quantity;
    }
}
