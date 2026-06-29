package com.re.greenphone.entity;

import com.re.greenphone.entity.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "PHONE_VARIANT", uniqueConstraints = {
        @UniqueConstraint(name = "UQ_PHONE_VARIANT", columnNames = {"PHONE_ID", "RAM", "STORAGE", "COLOR"})
})
public class PhoneVariant extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PHONE_ID", nullable = false)
    private Phone phone;

    @Column(name = "RAM", nullable = false, length = 50)
    private String ram;

    @Column(name = "STORAGE", nullable = false, length = 50)
    private String storage;

    @Column(name = "COLOR", nullable = false, length = 50)
    private String color;

    @Column(name = "PRICE", nullable = false, precision = 12, scale = 2)
    private BigDecimal price;

    @Column(name = "DISCOUNT_PRICE", precision = 12, scale = 2)
    private BigDecimal discountPrice;

    @Column(name = "STOCK_QUANTITY", nullable = false)
    @Builder.Default
    private Integer stockQuantity = 0;

    @Column(name = "SKU", unique = true, length = 100)
    private String sku;

    @Column(name = "STATUS", nullable = false, length = 30)
    @Builder.Default
    private String status = "ACTIVE";

    @OneToMany(mappedBy = "phoneVariant")
    @Builder.Default
    private List<CartItem> cartItems = new ArrayList<>();

    @OneToMany(mappedBy = "phoneVariant")
    @Builder.Default
    private List<OrderDetail> orderDetails = new ArrayList<>();
}
