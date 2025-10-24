package com.human.jdbc_ex.DAO;

import com.human.jdbc_ex.DTO.Lot;
import com.human.jdbc_ex.DTO.Process;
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
public class ProcessDao {
    private final JdbcTemplate jdbcTemplate;

    // 전체 공정 조회
    public List<Process> processList() {
        String query = "SELECT * FROM process";
        return jdbcTemplate.query(query, new ProcessRowMapper());
    }

    // 공정 검색
    public Process searchProcess(int processId) {
        String query = "SELECT * FROM process WHERE processId = ?";
        Process process = null;
        try {
            process =  jdbcTemplate.queryForObject(query, new Object[] {processId}, new ProcessDao.ProcessRowMapper());

        } catch (Exception e) {
            log.error("LOT 검색 실패 : {}", e.getMessage());
        }
        return process;
    }

    // 공정 등록
    public boolean insertProcess(Process process) {
        int result = 0;
        String query = "INSERT INTO process (" +
                "process_id, product_id, work_order_id, operator_id, equipment_id, start_time, end_time, process_type" +
                ") VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try {
            result = jdbcTemplate.update(
                    query,
                    process.getProcessId(),
                    process.getProductId(),
                    process.getWorkOrderId(),
                    process.getOperatorId(),
                    process.getEquipmentId(),
                    Timestamp.valueOf(process.getStartTime()),
                    Timestamp.valueOf(process.getEndTime()),
                    process.getProcessType()
            );
        } catch (Exception e) {
            log.error("공정 등록 실패 : {}", e.getMessage());
        }
        return result > 0;
    }

    // 공정 수정
    public boolean updateProcess(Process process) {
        int result = 0;
        String query = "UPDATE process SET " +
                "work_order_id = ?, " +
                "operator_id = ?, " +
                "equipment_id = ?, " +
                "start_time = ?, " +
                "end_time = ?, " +
                "process_type = ? " +
                "WHERE process_id = ?";
        try {
            result = jdbcTemplate.update(
                    query,
                    process.getWorkOrderId(),
                    process.getOperatorId(),
                    process.getEquipmentId(),
                    Timestamp.valueOf(process.getStartTime()),
                    Timestamp.valueOf(process.getEndTime()),
                    process.getProcessType(),
                    process.getProcessId()
            );
        } catch (Exception e) {
            log.error("공정 수정 실패 : {}", e.getMessage());
        }
        return result > 0;
    }

    // 공정 삭제
    public boolean deleteProcess(int processId) {
        int result = 0;
        String query = "DELETE FROM process WHERE process_id = ?";
        try {
            result = jdbcTemplate.update(query, processId);
        } catch (Exception e) {
            log.error("공정 삭제 실패 : {}", e.getMessage());
        }
        return result > 0;
    }

    private static class ProcessRowMapper implements RowMapper<Process> {
        @Override
        public Process mapRow(ResultSet rs, int rowNum) throws SQLException {
            return new Process(
                    rs.getInt("process_id"),
                    rs.getString("product_id"),
                    rs.getString("work_order_id"),
                    rs.getString("operator_id"),
                    rs.getString("equipment_id"),
                    rs.getTimestamp("start_time").toLocalDateTime(),
                    rs.getTimestamp("end_time").toLocalDateTime(),
                    rs.getString("process_type")
            );
        }
    }
}