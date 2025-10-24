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
import java.util.List;

@Repository
@Slf4j
@RequiredArgsConstructor
public class LotDao {
    private final JdbcTemplate jdbcTemplate;

    // 전체 LOT 조회
    public List<Lot> lotList() {
        String query = "SELECT * FROM lot";
        return jdbcTemplate.query(query, new LotRowMapper());
    }

    // LOT 검색
    public Lot searchLot(String lotNo) {
        String query = "SELECT * FROM lot WHERE lot_no = ?";
        Lot lot = null;
        try {
            lot =  jdbcTemplate.queryForObject(query, new Object[] {lotNo}, new LotDao.LotRowMapper());

        } catch (Exception e) {
            log.error("LOT 검색 실패 : {}", e.getMessage());
        }
        return lot;
    }

    // LOT 등록
    public boolean insertLot(Lot lot) {
        int result = 0;
        String query = "INSERT INTO lot (lot_no, product_id, process_id) VALUES (?, ?, ?)";
        try {
            result = jdbcTemplate.update(
                    query,
                    lot.getLotNo(),
                    lot.getProductId(),
                    lot.getProcessId()
            );
        } catch (Exception e) {
            log.error("LOT 등록 실패 : {}", e.getMessage());
        }
        return result > 0;
    }

    // LOT 수정
    public boolean updateLot(Lot lot) {
        int result = 0;
        String query = "UPDATE lot SET product_id = ?, process_id = ? WHERE lot_no = ?";
        try {
            result = jdbcTemplate.update(
                    query,
                    lot.getProductId(),
                    lot.getProcessId(),
                    lot.getLotNo()
            );
        } catch (Exception e) {
            log.error("LOT 수정 실패 : {}", e.getMessage());
        }
        return result > 0;
    }

    // LOT 삭제
    public boolean deleteLot(String lotNo) {
        int result = 0;
        String query = "DELETE FROM lot WHERE lot_no = ?";
        try {
            result = jdbcTemplate.update(query, lotNo);
        } catch (Exception e) {
            log.error("LOT 삭제 실패 : {}", e.getMessage());
        }
        return result > 0;
    }

    private static class LotRowMapper implements RowMapper<Lot> {
        @Override
        public Lot mapRow(ResultSet rs, int rowNum) throws SQLException {
            return new Lot(
                    rs.getString("lot_no"),
                    rs.getString("product_id"),
                    rs.getInt("process_id")
            );
        }
    }
}