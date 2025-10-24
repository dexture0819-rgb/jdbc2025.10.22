package com.human.jdbc_ex.DTO;

import lombok.*;

import java.time.LocalDateTime;

@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
public class WorkOrder {
    private String workOrderId;
    private String productId;
    private LocalDateTime orderDate;
    private LocalDateTime dueDate;
    private int quantity;

    @Override
    public String toString() {
        return "WorkOrder{" +
                "workOrderId='" + workOrderId + '\'' +
                ", productId='" + productId + '\'' +
                ", orderDate=" + orderDate + '\'' +
                ", dueDate=" + dueDate + '\'' +
                ", quantity=" + quantity +
                '}';
    }
}