package com.dealership.repository;

import com.dealership.model.Sale;
import com.dealership.util.DatabaseConnector;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class MySqlSaleRepositoryImpl implements SaleRepository {
    @Override
    public void save(Sale sale) {
        String sql = "INSERT INTO sales (car_vin, customer_id, salesperson_id, sale_price, sale_date) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, sale.getCar().getVin());
            pstmt.setString(2, sale.getCustomer().getUserId());
            pstmt.setString(3, sale.getSalesperson().getUserId());
            pstmt.setDouble(4, sale.getSalePrice());
            pstmt.setDate(5, Date.valueOf(sale.getSaleDate()));
            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}