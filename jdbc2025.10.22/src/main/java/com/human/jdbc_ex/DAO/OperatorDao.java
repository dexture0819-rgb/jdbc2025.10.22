package com.human.jdbc_ex.DAO;

import com.human.jdbc_ex.DTO.Operator;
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
public class OperatorDao {
    private final JdbcTemplate jdbcTemplate;

    // 전체 작업자 조회
    public List<Operator> operatorList() {
        String query = "SELECT * FROM operator";
        return jdbcTemplate.query(query, new OperatorRowMapper());
    }

    // 작업자 검색
    public Operator searchOperator(String operatorId) {
        String query = "SELECT * FROM operator WHERE operator_id = ?";
        Operator operator = null;
        try {
            operator = jdbcTemplate.queryForObject(query, new OperatorRowMapper(), operatorId);
        } catch (Exception e) {
            log.error("작업자 검색 실패 : {}", e.getMessage());
        }
        return operator;
    }

    // 작업자 등록
    public boolean insertOperator(Operator operator) {
        int result = 0;
        String query = "INSERT INTO operator (operator_id, operator_name, department, role) VALUES (?, ?, ?, ?)";
        try {
            result = jdbcTemplate.update(
                    query,
                    operator.getOperatorId(),
                    operator.getOperatorName(),
                    operator.getDepartment(),
                    operator.getRole()
            );
        } catch (Exception e) {
            log.error("작업자 등록 실패 : {}", e.getMessage());
        }
        return result > 0;
    }

    // 작업자 수정
    public boolean updateOperator(Operator operator) {
        int result = 0;
        String query = "UPDATE operator SET operator_name = ?, department = ?, role = ? WHERE operator_id = ?";
        try {
            result = jdbcTemplate.update(
                    query,
                    operator.getOperatorName(),
                    operator.getDepartment(),
                    operator.getRole(),
                    operator.getOperatorId()
            );
        } catch (Exception e) {
            log.error("작업자 수정 실패 : {}", e.getMessage());
        }
        return result > 0;
    }

    // 작업자 삭제
    public boolean deleteOperator(String operatorId) {
        int result = 0;
        String query = "DELETE FROM operator WHERE operator_id = ?";
        try {
            result = jdbcTemplate.update(query, operatorId);
        } catch (Exception e) {
            log.error("작업자 삭제 실패 : {}", e.getMessage());
        }
        return result > 0;
    }

    private static class OperatorRowMapper implements RowMapper<Operator> {
        @Override
        public Operator mapRow(ResultSet rs, int rowNum) throws SQLException {
            return new Operator(
                    rs.getString("operator_id"),
                    rs.getString("operator_name"),
                    rs.getString("department"),
                    rs.getString("role")
            );
        }
    }
}