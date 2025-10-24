package com.human.jdbc_ex.DTO;

import lombok.*;

import java.time.LocalDateTime;

@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
public class Process {
    private int processId;
    private String productId;
    private String workOrderId;
    private String operatorId;
    private String equipmentId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String processType;

    @Override
    public String toString() {
        return "Process{" +
                "processId='" + processId + '\'' +
                ", productId='" + productId + '\'' +
                ", workOrderId=" + workOrderId + '\'' +
                ", operatorId=" + operatorId + '\'' +
                ", equipmentId=" + equipmentId + '\'' +
                ", startTime=" + startTime + '\'' +
                ", endTime=" + endTime + '\'' +
                ", processType=" + processType +
                '}';
    }
}