package com.doan.CCPawVerse.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class OrderDTO {
    private Long id;
    private String status;
    private String statusDisplay;
    private BigDecimal totalAmount;
    private BigDecimal shippingFee;
    private BigDecimal discountAmount;
    private String discountCode;
    private BigDecimal finalAmount;
    private String shippingAddress;
    private String phone;
    private String customerName;
    private String note;
    private LocalDateTime createdAt;
    private List<OrderItemDTO> items;
}
