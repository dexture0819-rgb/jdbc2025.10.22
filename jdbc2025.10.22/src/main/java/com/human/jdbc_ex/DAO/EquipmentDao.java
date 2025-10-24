package com.human.jdbc_ex.DAO;

import com.human.jdbc_ex.DTO.Equipment;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
@Slf4j
@RequiredArgsConstructor
public class EquipmentDao {
    private final JdbcTemplate jdbcTemplate;

    // 전체 설비 조회
    public List<Equipment> equipmentList() {
        String query = "SELECT * FROM equipment";
        return jdbcTemplate.query(query, new EquipmentRowMapper());
    }

    // 설비 검색
    public Equipment searchEquipment(String equipmentId) {
        String query = "SELECT * FROM equipment WHERE equipment_id = ?";
        Equipment equipment = null;
        try {
            equipment = jdbcTemplate.queryForObject(query, new EquipmentRowMapper(), equipmentId);
        } catch (Exception e) {
            log.error("설비 검색 실패 : {}", e.getMessage());
        }
        return equipment;
    }

    // 설비 등록
    public boolean insertEquipment(Equipment equipment) {
        int result = 0;
        String query = "INSERT INTO equipment (equipment_id, equipment_name, equipment_type, location, status) VALUES (?, ?, ?, ?, ?)";
        try {
            result = jdbcTemplate.update(
                    query,
                    equipment.getEquipmentId(),
                    equipment.getEquipmentName(),
                    equipment.getEquipmentType(),
                    equipment.getLocation(),
                    equipment.getStatus()
            );
        } catch (Exception e) {
            log.error("설비 등록 실패 : {}", e.getMessage());
        }
        return result > 0;
    }

    // 설비 수정
    public boolean updateEquipment(Equipment equipment) {
        int result = 0;
        String query = "UPDATE equipment SET equipment_name = ?, equipment_type = ?, location = ?, status = ? WHERE equipment_id = ?";
        try {
            result = jdbcTemplate.update(
                    query,
                    equipment.getEquipmentName(),
                    equipment.getEquipmentType(),
                    equipment.getLocation(),
                    equipment.getStatus(),
                    equipment.getEquipmentId()
            );
        } catch (Exception e) {
            log.error("설비 수정 실패 : {}", e.getMessage());
        }
        return result > 0;
    }

    // 설비 삭제
    public boolean deleteEquipment(String equipmentId) {
        int result = 0;
        String query = "DELETE FROM equipment WHERE equipment_id = ?";
        try {
            result = jdbcTemplate.update(query, equipmentId);
        } catch (Exception e) {
            log.error("설비 삭제 실패 : {}", e.getMessage());
        }
        return result > 0;
    }

    private static class EquipmentRowMapper implements RowMapper<Equipment> {
        @Override
        public Equipment mapRow(ResultSet rs, int rowNum) throws SQLException {
            return new Equipment(
                    rs.getString("equipment_id"),
                    rs.getString("equipment_name"),
                    rs.getString("equipment_type"),
                    rs.getString("location"),
                    rs.getString("status")
            );
        }
    }
}