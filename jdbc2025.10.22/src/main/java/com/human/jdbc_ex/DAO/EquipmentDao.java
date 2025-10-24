package com.human.jdbc_ex.DAO;

import com.human.jdbc_ex.DTO.Equipment;
import com.human.jdbc_ex.DTO.Lot;
import com.human.jdbc_ex.DTO.Process;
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

    public List<Equipment> EquipmentList() {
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
            log.error("LOT 검색 실패 : {}", e.getMessage());
        }
        return equipment;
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
