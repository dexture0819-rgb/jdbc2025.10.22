package com.human.jdbc_ex.DAO;

import com.human.jdbc_ex.DTO.EquipmentOperator;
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
public class EquipmentOperatorDao {
    private final JdbcTemplate jdbcTemplate;

    public List<EquipmentOperator> equipmentOperatorList() {
        String query = """
                SELECT
                    e.equipment_id,
                    e.equipment_name,
                    e.status AS equipment_status,
                    o.operator_id,
                    o.operator_name,
                    o.department,
                    o.role
                FROM EQUIPMENT e
                CROSS JOIN OPERATOR o
                WHERE e.status = '대기'
                  AND o.ROLE = '작업자'
                  AND NOT EXISTS (
                        SELECT 1
                        FROM PROCESS p
                        WHERE p.equipment_id = e.equipment_id
                          AND SYSDATE BETWEEN p.start_time AND p.end_time
                    )
                  AND NOT EXISTS (
                        SELECT 1
                        FROM PROCESS p2
                        WHERE p2.operator_id = o.operator_id
                          AND SYSDATE BETWEEN p2.start_time AND p2.end_time
                    )
                ORDER BY e.equipment_id, o.operator_id""";
        return jdbcTemplate.query(query, new EquipmentOperatorRowMapper());
    }

    private static class EquipmentOperatorRowMapper implements RowMapper<EquipmentOperator> {

        @Override
        public EquipmentOperator mapRow(ResultSet rs, int rowNum) throws SQLException {
            return new EquipmentOperator(
                    rs.getString("equipment_id"),
                    rs.getString("equipment_name"),
                    rs.getString("equipment_status"),
                    rs.getString("operator_id"),
                    rs.getString("operator_name"),
                    rs.getString("department"),
                    rs.getString("role")
            );
        }
    }
}