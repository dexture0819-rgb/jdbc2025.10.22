package com.human.jdbc_ex.DAO;

import com.human.jdbc_ex.DTO.Inventory;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

@Repository
@Slf4j
@RequiredArgsConstructor
public class InventoryDao {
    private final JdbcTemplate jdbcTemplate;

    // 전체 재고 조회
    public List<Inventory> inventoryList() {
        String query = "SELECT * FROM inventory";
        return jdbcTemplate.query(query, new InventoryRowMapper());
    }

    // 재고 등록
    public boolean insertInventory(Inventory inventory) {
        int result = 0;
        String query = "INSERT INTO inventory (" +
                "inventory_id, product_id, lot_no, quantity, unit, location, status, last_update, remarks" +
                ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try {
            result = jdbcTemplate.update(
                    query,
                    inventory.getInventoryId(),
                    inventory.getProductId(),
                    inventory.getLotNo(),
                    inventory.getQuantity(),
                    inventory.getUnit(),
                    inventory.getLocation(),
                    inventory.getStatus(),
                    Timestamp.valueOf(inventory.getLastUpdate()),
                    inventory.getRemarks()
            );
        } catch (Exception e) {
            log.error("재고 등록 실패 : {}", e.getMessage());
        }
        return result > 0;
    }

    // 재고 수정
    public boolean updateInventory(Inventory inventory) {
        int result = 0;
        String query = "UPDATE inventory SET " +
                "product_id = ?, lot_no = ?, quantity = ?, unit = ?, location = ?, status = ?, last_update = ?, remarks = ? " +
                "WHERE inventory_id = ?";
        try {
            result = jdbcTemplate.update(
                    query,
                    inventory.getProductId(),
                    inventory.getLotNo(),
                    inventory.getQuantity(),
                    inventory.getUnit(),
                    inventory.getLocation(),
                    inventory.getStatus(),
                    Timestamp.valueOf(inventory.getLastUpdate()),
                    inventory.getRemarks(),
                    inventory.getInventoryId()
            );
        } catch (Exception e) {
            log.error("재고 수정 실패 : {}", e.getMessage());
        }
        return result > 0;
    }

    // 재고 삭제
    public boolean deleteInventory(String inventoryId) {
        int result = 0;
        String query = "DELETE FROM inventory WHERE inventory_id = ?";
        try {
            result = jdbcTemplate.update(query, inventoryId);
        } catch (Exception e) {
            log.error("재고 삭제 실패 : {}", e.getMessage());
        }
        return result > 0;
    }

    private static class InventoryRowMapper implements RowMapper<Inventory> {
        @Override
        public Inventory mapRow(ResultSet rs, int rowNum) throws SQLException {
            return new Inventory(
                    rs.getString("inventory_id"),
                    rs.getString("product_id"),
                    rs.getString("lot_no"),
                    rs.getInt("quantity"),
                    rs.getString("unit"),
                    rs.getString("location"),
                    rs.getString("status"),
                    rs.getTimestamp("last_update").toLocalDateTime(),
                    rs.getString("remarks")
            );
        }
    }
}