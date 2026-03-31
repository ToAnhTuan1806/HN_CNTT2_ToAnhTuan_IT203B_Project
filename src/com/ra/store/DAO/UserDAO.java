package com.ra.store.DAO;

import com.ra.store.model.User;
import com.ra.store.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {
    public boolean insert(User user) {
        String sql = "insert into users(full_name, email, phone, address, password, role) values(?, ?, ?, ?, ?, ?)";

        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, user.getFullName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPhone());
            ps.setString(4, user.getAddress());
            ps.setString(5, user.getPassword());
            ps.setString(6, user.getRole());

            return ps.executeUpdate() > 0;
        }catch(Exception e) {
            System.out.println("Lỗi khi thêm người dùng");
        }
        return false;
    }

    // tim user theo email (dang nhap hoac ktra trung)
    public User findByEmail(String email) {
        String sql = "select * from users where email = ?";

        try(Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);

            try(ResultSet rs = ps.executeQuery()) {
                if(rs.next()) {
                    User user = new User();
                    user.setId(rs.getInt("id"));
                    user.setFullName(rs.getString("full_name"));
                    user.setEmail(rs.getString("email"));
                    user.setPhone(rs.getString("phone"));
                    user.setAddress(rs.getString("address"));
                    user.setPassword(rs.getString("password"));
                    user.setRole(rs.getString("role"));
                    return user;
                }
            }
        }catch (Exception e) {
            System.out.println("Lỗi khi tìm user theo email");
        }
        return null;
    }
}
