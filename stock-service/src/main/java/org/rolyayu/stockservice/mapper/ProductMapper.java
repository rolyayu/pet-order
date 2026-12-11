package org.rolyayu.stockservice.mapper;

import org.rolyayu.stockservice.domain.Product;
import org.rolyayu.stockservice.domain.ProductBaseDescription;
import org.rolyayu.stockservice.domain.prod_descriptions.ShoeDescription;
import org.rolyayu.stockservice.dto.AlterProductDto;
import org.rolyayu.stockservice.dto.ProductBaseDescDto;
import org.rolyayu.stockservice.dto.ProductShoeDescDto;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class ProductMapper {
    public ProductBaseDescription mapDescDtoToDesc(ProductBaseDescDto dto) {
        if (dto instanceof ProductShoeDescDto shoeDto) {
            ShoeDescription desc = new ShoeDescription();
            desc.setColor(shoeDto.getColor());
            desc.setFullness(shoeDto.getFullness());
            desc.setSize(shoeDto.getSize());
            desc.setMatUpper(shoeDto.getMatUpper());
            desc.setDisplayName(shoeDto.getDisplayName());
            desc.setProductDescription(shoeDto.getDescription());
            return desc;
        }
        throw new IllegalArgumentException("Unknown description type");
    }

    public Product mapDtoToProduct(AlterProductDto dto) {
        Product product = new Product();
        product.setDescription(this.mapDescDtoToDesc(dto.desc()));
        product.setArt(dto.art());
        product.setQuantityType(dto.quantityType());
        product.setQuantity(BigDecimal.ZERO);
        return product;
    }
}
