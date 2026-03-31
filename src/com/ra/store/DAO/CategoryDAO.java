package com.ra.store.DAO;

import com.ra.store.model.Category;
import com.ra.store.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CategoryDAO {
    public List<Category> findAll(){
        List<Category> categories = new ArrayList<>();
        String sql = "select * from categories where is_deleted = false order by id";

        // ket noi db
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Category category = new Category();
                category.setId(rs.getInt("id"));
                category.setName(rs.getString("name"));
                category.setDescription(rs.getString("description"));
                categories.add(category);
            }
        } catch (Exception e){
            System.out.println("Lỗi khi lấy danh sách danh mục");
        }
        return categories;
    }

    // them danh muc
    public boolean insert(Category category){
        String sql = "insert into categories(name,description) values(?,?)";
        try(Connection conn= DBConnection.getConnection();
        PreparedStatement ps= conn.prepareStatement(sql)){
            ps.setString(1, category.getName());
            ps.setString(2, category.getDescription());

            return ps.executeUpdate()>0;
        } catch (Exception e){
            System.out.println("Lỗi khi thêm danh mục");
        }
        return false;
    }

    // sua danh muc
    public boolean update(Category category){
        String sql = "update categories set name=?,description=? where id=?";
        try(Connection conn =DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, category.getName());
            ps.setString(2, category.getDescription());
            ps.setInt(3, category.getId());
            return ps.executeUpdate()>0;

        }catch (Exception e){
            System.out.println("Lỗi khi cập nhật danh mục");
        }
        return false;
    }

    // xoa theo id
    public boolean deleteById(int id){
        String sql = "update categories set is_deleted = true where id=?";
        try(Connection conn =DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1, id);
            return ps.executeUpdate()>0;

        } catch (Exception e) {
            System.out.println("Lỗi khi xoá danh mục");
        }
        return false;
    }

    // tìm theo id
    public Category findById(int id){
        String sql = "select * from categories where id=? and is_deleted = false";
        try(Connection conn =DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1, id);
            try(ResultSet rs = ps.executeQuery()){
                if (rs.next()) {
                    Category category = new Category();
                    category.setId(rs.getInt("id"));
                    category.setName(rs.getString("name"));
                    category.setDescription(rs.getString("description"));
                    return category;
                }
            }
        } catch (Exception e) {
            System.out.println("Lỗi khi tìm danh muc theo id");
        }
        return null;
    }

    // thim theo ten
    public Category findByName(String name){
        String sql = "select * from categories where name=?";
        try(Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, name);

            try(ResultSet rs = ps.executeQuery()){
                if (rs.next()) {
                    Category category = new Category();
                    category.setId(rs.getInt("id"));
                    category.setName(rs.getString("name"));
                    category.setDescription(rs.getString("description"));
                    return category;
                }
            }
        } catch (Exception e){
            System.out.println("Lỗi khi tìm danh mục theo tên");
        }
        return null;
    }
}
