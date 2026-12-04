package org.rolyayu.orderservice.dto;

import lombok.Getter;

import java.util.List;

@Getter
public class AlterOrderDto {
    private List<Good> goods;

    @Getter
    public static class Good {
        private String art;
        private int quantity;
    }
}
