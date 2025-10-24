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