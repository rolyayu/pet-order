package org.rolyayu.stockservice.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ProductShoeDescDto extends ProductBaseDescDto{
    private String color;

    private double size;

    private String matUpper;

    private String fullness;
}
