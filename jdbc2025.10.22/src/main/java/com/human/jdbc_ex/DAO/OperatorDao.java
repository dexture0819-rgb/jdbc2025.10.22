package com.human.jdbc_ex.DAO;

import com.human.jdbc_ex.DTO.*;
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
            log.error("LOT 검색 실패 : {}", e.getMessage());
        }
        return operator;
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
