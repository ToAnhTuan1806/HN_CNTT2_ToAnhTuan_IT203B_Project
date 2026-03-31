package com.ra.store.DAO;

import com.ra.store.model.OrderDetail;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class OrderDetailDAO {
    // them chi tiet don hang = connection transaction tu ben ngoai
    public boolean insert(OrderDetail orderDetail, Connection conn) throws SQLException {
        String sql = "insert into order_details(order_id, product_id, quantity, unit_price, subtotal) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, orderDetail.getOrderId());
            ps.setString(2, orderDetail.getProductId());
            ps.setInt(3, orderDetail.getQuantity());
            ps.setBigDecimal(4, orderDetail.getUnitPrice());
            ps.setBigDecimal(5, orderDetail.getSubtotal());

            return ps.executeUpdate() > 0;
        }
    }
}
