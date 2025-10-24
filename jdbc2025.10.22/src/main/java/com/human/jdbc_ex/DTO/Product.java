package com.human.jdbc_ex.DTO;

import lombok.*;

@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
public class Product {
    private String productId;
    private String productName;
    private String productType;

    @Override
    public String toString() {
        return "Product{" +
                "productId='" + productId + '\'' +
                ", productName='" + productName + '\'' +
                ", productType='" + productType +
                '}';
    }
}