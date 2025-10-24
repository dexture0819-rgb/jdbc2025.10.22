package com.human.jdbc_ex.DTO;

import lombok.*;

@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
public class Equipment {
    private String equipmentId;
    private String equipmentName;
    private String equipmentType;
    private String location;
    private String status;

    @Override
    public String toString() {
        return "Equipment{" +
                "equipmentId='" + equipmentId + '\'' +
                ", equipmentName='" + equipmentName + '\'' +
                ", equipmentType='" + equipmentType + '\'' +
                ", location='" + location + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}