package com.human.jdbc_ex.DAO;

import com.human.jdbc_ex.DTO.WorkOrder;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

@Repository
@Slf4j
@RequiredArgsConstructor
public class WorkOrderDao {
    private final JdbcTemplate jdbcTemplate;

    // 작업지시 등록
    public List<WorkOrder> workOrderList() {
        String query = "SELECT * FROM work_order";
        return jdbcTemplate.query(query, new WorkOrderRowMapper());
    }

    // 작업지시 삽입
    public boolean insertWorkOrder(WorkOrder workOrder) {
        int result = 0;
        String query = "INSERT INTO work_order(" +
                "work_order_id, product_id, order_date, due_date, quantity" +
                ")" +
                "VALUES(?, ?, ?, ?, ?)";
        try {
            result = jdbcTemplate.update(
                    query,
                    workOrder.getWorkOrderId(),
                    workOrder.getProductId(),
                    workOrder.getOrderDate(),
                    workOrder.getDueDate(),
                    workOrder.getQuantity());
        } catch (Exception e) {
            log.error("작업지시 등록 실패 : {}", e.getMessage());
        }
        return result > 0;
    }

    // 작업지시 수정
    public boolean updateWorkOrder(WorkOrder workOrder) {
        int result = 0;
        String query = "UPDATE work_order SET product_id = ?," +
                                            "order_date = ?," +
                                            "due_date = ?," +
                                            "quantity = ?" +
                                            "WHERE work_order_id = ?";
        try {
            result = jdbcTemplate.update(
                    query,
                    workOrder.getProductId(),
                    workOrder.getOrderDate(),
                    workOrder.getDueDate(),
                    workOrder.getQuantity(),
                    workOrder.getWorkOrderId());
        } catch (Exception e) {
            log.error("작업지시 수정 실패 : {}", e.getMessage());
        }
        return result > 0;
    }

    // 작업지시 삭제
    public boolean deleteWorkOrder(String workOrderId) {
        int result = 0;
        String query = "DELETE FROM work_order WHERE work_order_id = ?";
        try {
            result = jdbcTemplate.update(query, workOrderId);
        } catch (Exception e) {
            log.error("작업지시 제거 실패 : {}", e.getMessage());
        }
        return result > 0;
    }

    private static class WorkOrderRowMapper implements RowMapper<WorkOrder> {
        @Override
        public WorkOrder mapRow(ResultSet rs, int rowNum) throws SQLException {
            return new WorkOrder(
                    rs.getString("work_order_id"),
                    rs.getString("product_id"),
                    rs.getTimestamp("order_date").toLocalDateTime(),
                    rs.getTimestamp("due_date").toLocalDateTime(),
                    rs.getInt("quantity")
            );
        }
    }
}
