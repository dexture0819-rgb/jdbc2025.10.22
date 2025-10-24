package com.human.jdbc_ex.DTO;

import lombok.*;

@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
public class Operator {
    private String operatorId;
    private String operatorName;
    private String department;
    private String role;

    @Override
    public String toString() {
        return "Operator{" +
                "operatorId='" + operatorId + '\'' +
                ", operatorName='" + operatorName + '\'' +
                ", department='" + department + '\'' +
                ", role='" + role + '\'' +
                '}';
    }
}