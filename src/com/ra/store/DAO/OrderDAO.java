package com.ra.store.DAO;

import com.ra.store.model.Order;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderDAO {
    // thme don hang moi = Transaction connection truyen tu ngoai vao
        // tra ve order_id vua tao
    public int insert(Order order, Connection conn) throws SQLException {
        String sql = "insert into orders(user_id, total_amount, status, shipping_address) values (?, ?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, order.getUserId());
            ps.setBigDecimal(2, order.getTotalAmount());
            ps.setString(3, order.getStatus());
            ps.setString(4, order.getShippingAddress());

            int affectedRows = ps.executeUpdate();
            if (affectedRows > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        return rs.getInt(1);
                    }
                }
            }
        }
        return -1;
    }

    // lay lich su don hang theo user_id
    public List<Order> findByUserId(int userId, Connection conn) throws SQLException {
        List<Order> orders = new ArrayList<>();
        String sql = """
            select o.id, o.user_id, o.total_amount, o.status, o.shipping_address, o.created_at,
                   group_concat(p.name SEPARATOR ', ') as product_names
            from orders o
            join order_details od ON o.id = od.order_id
            join products p ON od.product_id = p.id
            where o.user_id = ?
            group by o.id, o.user_id, o.total_amount, o.status, o.shipping_address, o.created_at
            order by o.created_at desc 
            """;

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Order order = new Order();
                    order.setId(rs.getInt("id"));
                    order.setUserId(rs.getInt("user_id"));
                    order.setTotalAmount(rs.getBigDecimal("total_amount"));
                    order.setStatus(rs.getString("status"));
                    order.setShippingAddress(rs.getString("shipping_address"));
                    order.setProductNames(rs.getString("product_names"));

                    Timestamp createdAt = rs.getTimestamp("created_at");
                    if (createdAt != null) {
                        order.setCreatedAt(createdAt.toLocalDateTime());
                    }
                    orders.add(order);
                }
            }
        }
        return orders;
    }


  // lay toan bo don hang cua he thong
    public List<Order> findAll(Connection conn) throws SQLException {
        List<Order> orders = new ArrayList<>();
        String sql = """
            select o.id, o.user_id, u.full_name AS customer_name, o.total_amount, o.status, o.shipping_address, o.created_at,
                   group_concat(p.name SEPARATOR ', ') as product_names
            from orders o
            join users u ON o.user_id = u.id
            join order_details od ON o.id = od.order_id
            join products p ON od.product_id = p.id
            group by o.id, o.user_id, u.full_name, o.total_amount, o.status, o.shipping_address, o.created_at
            order by o.created_at desc
            """;

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Order order = new Order();
                order.setId(rs.getInt("id"));
                order.setUserId(rs.getInt("user_id"));
                order.setCustomerName(rs.getString("customer_name"));
                order.setTotalAmount(rs.getBigDecimal("total_amount"));
                order.setStatus(rs.getString("status"));
                order.setShippingAddress(rs.getString("shipping_address"));
                order.setProductNames(rs.getString("product_names"));

                Timestamp createdAt = rs.getTimestamp("created_at");
                if (createdAt != null) {
                    order.setCreatedAt(createdAt.toLocalDateTime());
                }
                orders.add(order);
            }
        }
        return orders;
    }

    // tim don hang theo id
    public Order findById(int orderId, Connection conn) throws SQLException {
        String sql = "select * from orders where id = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, orderId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Order order = new Order();
                    order.setId(rs.getInt("id"));
                    order.setUserId(rs.getInt("user_id"));
                    order.setTotalAmount(rs.getBigDecimal("total_amount"));
                    order.setStatus(rs.getString("status"));
                    order.setShippingAddress(rs.getString("shipping_address"));

                    Timestamp createdAt = rs.getTimestamp("created_at");
                    if (createdAt != null) {
                        order.setCreatedAt(createdAt.toLocalDateTime());
                    }
                    return order;
                }
            }
        }
        return null;
    }

    // cap nhat trang thai don hang
    public boolean updateStatus(int orderId, String newStatus, Connection conn) throws SQLException {
        String sql = "update orders set status = ? where id = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, newStatus);
            ps.setInt(2, orderId);

            return ps.executeUpdate() > 0;
        }
    }
}
