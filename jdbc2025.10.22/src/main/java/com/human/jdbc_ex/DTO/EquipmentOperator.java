package com.human.jdbc_ex.DTO;

import lombok.*;

@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
public class EquipmentOperator {
    private String equipmentId;
    private String equipmentName;
    private String equipmentStatus;
    private String operatorId;
    private String operatorName;
    private String department;
    private String role;

    @Override
    public String toString() {
        return "EquipmentOperator{" +
                "equipmentId='" + equipmentId + '\'' +
                ", equipmentName='" + equipmentName + '\'' +
                ", equipmentStatus='" + equipmentStatus + '\'' +
                ", operatorId='" + operatorId + '\'' +
                ", operatorName='" + operatorName + '\'' +
                ", department='" + department + '\'' +
                ", role='" + role + '\'' +
                '}';
    }
}