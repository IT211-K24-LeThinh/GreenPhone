package com.re.greenphone.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PhoneVariantRequest {

    @NotBlank(message = "RAM is required")
    private String ram;

    @NotBlank(message = "Storage is required")
    private String storage;

    @NotBlank(message = "Color is required")
    private String color;

    @NotNull(message = "Price is required")
    @Min(value = 0, message = "Price must be >= 0")
    private BigDecimal price;

    private BigDecimal discountPrice;

    @Min(value = 0, message = "Stock quantity must be >= 0")
    @Builder.Default
    private Integer stockQuantity = 0;

    private String sku;
}
