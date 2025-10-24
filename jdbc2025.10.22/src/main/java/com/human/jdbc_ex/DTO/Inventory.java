package com.human.jdbc_ex.DTO;

import lombok.*;
import java.time.LocalDateTime;

@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
public class Inventory {
    private String inventoryId;
    private String productId;
    private String lotNo;
    private int quantity;
    private String unit;
    private String location;
    private String status;
    private LocalDateTime lastUpdate;
    private String remarks;

    @Override
    public String toString() {
        return "Inventory{" +
                "inventoryId='" + inventoryId + '\'' +
                ", productId='" + productId + '\'' +
                ", lotNo='" + lotNo + '\'' +
                ", quantity=" + quantity +
                ", unit='" + unit + '\'' +
                ", location='" + location + '\'' +
                ", status='" + status + '\'' +
                ", lastUpdate=" + lastUpdate +
                ", remarks='" + remarks + '\'' +
                '}';
    }
}