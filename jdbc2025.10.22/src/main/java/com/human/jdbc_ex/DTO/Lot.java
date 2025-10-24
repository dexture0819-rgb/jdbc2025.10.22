package com.human.jdbc_ex.DTO;

import lombok.*;

@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
public class Lot {
    private String lotNo;
    private String productId;
    private int processId;

    @Override
    public String toString() {
        return "Lot{" +
                "lotNo='" + lotNo + '\'' +
                ", productId='" + productId + '\'' +
                ", processId=" + processId +
                '}';
    }
}