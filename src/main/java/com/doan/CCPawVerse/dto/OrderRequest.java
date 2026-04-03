package com.doan.CCPawVerse.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class OrderRequest {

    @NotBlank(message = "Địa chỉ giao hàng không được để trống")
    private String shippingAddress;

    @NotBlank(message = "Số điện thoại không được để trống")
    private String phone;

    @NotBlank(message = "Tên người nhận không được để trống")
    private String customerName;

    private String note;

    private String discountCode;

    @NotNull(message = "Phí vận chuyển không được để trống")
    private BigDecimal shippingFee;
}
