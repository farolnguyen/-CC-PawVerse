package com.doan.CCPawVerse.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
public class ProductDTO {
    private Long id;
    private String name;
    private Long categoryId;
    private String categoryName;
    private String brand;
    private BigDecimal price;
    private BigDecimal originalPrice;
    private String description;
    private String image;
    private List<String> images;
    private Integer stock;
    private Double rating;
    private Integer sold;
    private Integer discountPercent;
}
