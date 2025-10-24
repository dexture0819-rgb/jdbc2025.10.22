package com.human.jdbc_ex.DAO;

import com.human.jdbc_ex.DTO.Product;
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
public class ProductDao {
    private final JdbcTemplate jdbcTemplate;

    // 전체 제품 조회
    public List<Product> productList() {
        String query = "SELECT * FROM product";
        return jdbcTemplate.query(query, new ProductRowMapper());
    }

    // 제품 검색
    public Product searchProduct(String productNo) {
        String query = "SELECT * FROM product WHERE product_no = ?";
        Product product = null;
        try {
            product =  jdbcTemplate.queryForObject(query, new Object[] {productNo}, new ProductDao.ProductRowMapper());

        } catch (Exception e) {
            log.error("LOT 검색 실패 : {}", e.getMessage());
        }
        return product;
    }

    // 제품 등록
    public boolean insertProduct(Product product) {
        int result = 0;
        String query = "INSERT INTO product (product_id, product_name, product_type) VALUES (?, ?, ?)";
        try {
            result = jdbcTemplate.update(
                    query,
                    product.getProductId(),
                    product.getProductName(),
                    product.getProductType()
            );
        } catch (Exception e) {
            log.error("제품 등록 실패 : {}", e.getMessage());
        }
        return result > 0;
    }

    // 제품 수정
    public boolean updateProduct(Product product) {
        int result = 0;
        String query = "UPDATE product SET product_name = ?, product_type = ? WHERE product_id = ?";
        try {
            result = jdbcTemplate.update(
                    query,
                    product.getProductName(),
                    product.getProductType(),
                    product.getProductId()
            );
        } catch (Exception e) {
            log.error("제품 수정 실패 : {}", e.getMessage());
        }
        return result > 0;
    }

    // 제품 삭제
    public boolean deleteProduct(String productId) {
        int result = 0;
        String query = "DELETE FROM product WHERE product_id = ?";
        try {
            result = jdbcTemplate.update(query, productId);
        } catch (Exception e) {
            log.error("제품 삭제 실패 : {}", e.getMessage());
        }
        return result > 0;
    }

    private static class ProductRowMapper implements RowMapper<Product> {
        @Override
        public Product mapRow(ResultSet rs, int rowNum) throws SQLException {
            return new Product(
                    rs.getString("product_id"),
                    rs.getString("product_Name"),
                    rs.getString("product_type")
            );
        }
    }
}