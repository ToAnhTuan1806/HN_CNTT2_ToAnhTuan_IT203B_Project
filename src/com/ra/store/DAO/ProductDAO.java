package com.ra.store.DAO;

import com.ra.store.model.Product;
import com.ra.store.util.DBConnection;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

// thao tac vs bang products
public class ProductDAO {
    // lay toan bo ds sp
    public List<Product> findAll(){
        List<Product> products = new ArrayList<>();
        String sql = "select * from products order by created_at desc";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Product product = new Product();
                product.setId(rs.getString("id"));
                product.setName(rs.getString("name"));
                product.setBrand(rs.getString("brand"));
                product.setStorage(rs.getString("storage"));
                product.setColor(rs.getString("color"));
                product.setPrice(rs.getBigDecimal("price"));
                product.setStock(rs.getInt("stock"));
                product.setDescription(rs.getString("description"));
                product.setCategoryId(rs.getInt("category_id"));
                products.add(product);
            }
        }catch(Exception e){
            System.out.println("Lỗi khi lấy danh sách sản phẩm");
        }
        return products;
    }

    // tim sp theo ma sp
    public Product findById(String id){
        String sql = "select * from products where id = ?";

        try(Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setString(1,id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Product product = new Product();
                    product.setId(rs.getString("id"));
                    product.setName(rs.getString("name"));
                    product.setBrand(rs.getString("brand"));
                    product.setStorage(rs.getString("storage"));
                    product.setColor(rs.getString("color"));
                    product.setPrice(rs.getBigDecimal("price"));
                    product.setStock(rs.getInt("stock"));
                    product.setDescription(rs.getString("description"));
                    product.setCategoryId(rs.getInt("category_id"));
                    return product;
                }
            }
        }catch (Exception e){
            System.out.println("Lỗi khi tìm sản phẩm theo id");
        }
        return null;
    }

    // tim sp theo ten (dung LIKE tim kiem tuong doi)
    public List<Product> findByName(String keyword){
        List<Product> products = new ArrayList<>();
        String sql = "select * from products where name like ? order by created_at desc";

        try(Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setString(1,"%"+keyword+"%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Product product = new Product();
                    product.setId(rs.getString("id"));
                    product.setName(rs.getString("name"));
                    product.setBrand(rs.getString("brand"));
                    product.setStorage(rs.getString("storage"));
                    product.setColor(rs.getString("color"));
                    product.setPrice(rs.getBigDecimal("price"));
                    product.setStock(rs.getInt("stock"));
                    product.setDescription(rs.getString("description"));
                    product.setCategoryId(rs.getInt("category_id"));
                    products.add(product);
                }
            }
        }catch (Exception e){
            System.out.println("Lỗi khi tìm kiếm sản phẩm");
        }
        return products;
    }

    // them sp moi vao database
    public boolean insert(Product product){
        String sql= "insert into products(id, name, brand, storage, color, price, stock, description, category_id) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try(Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setString(1,product.getId());
            ps.setString(2,product.getName());
            ps.setString(3,product.getBrand());
            ps.setString(4,product.getStorage());
            ps.setString(5,product.getColor());
            ps.setBigDecimal(6,product.getPrice());
            ps.setInt(7,product.getStock());
            ps.setString(8,product.getDescription());
            ps.setInt(9,product.getCategoryId());

            return ps.executeUpdate()>0;
        }catch (Exception e){
            System.out.println("Lỗi khi them sản phẩm");
        }
        return false;
    }

    // cap nhat thog tin sp theo id
    public boolean update(Product product){
        String sql= "update products set name = ?, brand = ?, storage = ?, color = ?, price = ?, stock = ?, description = ?, category_id = ? WHERE id = ?";

        try(Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setString(1,product.getName());
            ps.setString(2,product.getBrand());
            ps.setString(3,product.getStorage());
            ps.setString(4,product.getColor());
            ps.setBigDecimal(5,product.getPrice());
            ps.setInt(6,product.getStock());
            ps.setString(7,product.getDescription());
            ps.setInt(8,product.getCategoryId());
            ps.setString(9,product.getId());

            return ps.executeUpdate()>0;
        }catch (Exception e){
            System.out.println("Lỗi khi cập nhật sản phẩm");
        }
        return false;
    }

    // xoa sp theo id
    public boolean deleteById(String id){
        String sql = "delete from products where id = ?";
        try(Connection conn =DBConnection.getConnection();
        PreparedStatement ps= conn.prepareStatement(sql)){
            ps.setString(1,id);
            return ps.executeUpdate()>0;
        }catch (Exception e){
            System.out.println("Lỗi khi xoá sản phẩm");
        }
        return false;
    }

    // sap xep sp theo gia tang dan
    public List<Product> sortByPriceAsc(){
        List<Product> products = new ArrayList<>();
        String sql = "select * from products order by price asc";

        try(Connection conn=DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Product product = new Product();
                product.setId(rs.getString("id"));
                product.setName(rs.getString("name"));
                product.setBrand(rs.getString("brand"));
                product.setStorage(rs.getString("storage"));
                product.setColor(rs.getString("color"));
                product.setPrice(rs.getBigDecimal("price"));
                product.setStock(rs.getInt("stock"));
                product.setDescription(rs.getString("description"));
                product.setCategoryId(rs.getInt("category_id"));
                products.add(product);
            }

        }catch (Exception e){
            System.out.println("Lỗi khi sắp xếp tăng dần");
        }
        return products;
    }

    // sap xep sp theo gia giam dan
    public List<Product> sortByPriceDesc(){
        List<Product> products = new ArrayList<>();
        String sql = "select * from products order by price desc ";

        try(Connection conn=DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Product product = new Product();
                product.setId(rs.getString("id"));
                product.setName(rs.getString("name"));
                product.setBrand(rs.getString("brand"));
                product.setStorage(rs.getString("storage"));
                product.setColor(rs.getString("color"));
                product.setPrice(rs.getBigDecimal("price"));
                product.setStock(rs.getInt("stock"));
                product.setDescription(rs.getString("description"));
                product.setCategoryId(rs.getInt("category_id"));
                products.add(product);
            }

        }catch (Exception e){
            System.out.println("Lỗi khi sắp xếp giảm dần");
        }
        return products;
    }


    // ktra mot danh muc con sp hay khong
        // true neu con it nhat 1 sp false neu k co
    public boolean existsByCategoryId(int categoryId){
        String sql = "select * from products where category_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, categoryId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }

        } catch (Exception e) {
            System.out.println("Lỗi khi kiểm tra sản phẩm theo danh mục");
        }
        return false;
    }

    // dem slg sp thuoc 1 danh muc
    public int countByCategoryId(int categoryId){
        String sql = "select count(*) from products where category_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, categoryId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (Exception e) {
            System.out.println("Lỗi khi đếm sản phẩm theo danh mục");
        }
        return 0;
    }


    // lay ds sp con hang
    public List<Product> findAllInStock(){
        List<Product> products = new ArrayList<>();
        String sql = "select * from products where stock >0 order by created_at asc";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Product product = new Product();
                product.setId(rs.getString("id"));
                product.setName(rs.getString("name"));
                product.setBrand(rs.getString("brand"));
                product.setStorage(rs.getString("storage"));
                product.setColor(rs.getString("color"));
                product.setPrice(rs.getBigDecimal("price"));
                product.setStock(rs.getInt("stock"));
                product.setDescription(rs.getString("description"));
                product.setCategoryId(rs.getInt("category_id"));
                products.add(product);
            }

        } catch (Exception e) {
            System.out.println("Lỗi khi lấy sản phẩm còn hàng");
        }
        return products;
    }

    // loc sp con hang theo hang
    public List<Product> findInStockByBrand(String brand) {
        List<Product> products = new ArrayList<>();
        String sql = "select * from products where stock>0 and brand like ? order by created_at asc";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + brand + "%");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Product product = new Product();
                    product.setId(rs.getString("id"));
                    product.setName(rs.getString("name"));
                    product.setBrand(rs.getString("brand"));
                    product.setStorage(rs.getString("storage"));
                    product.setColor(rs.getString("color"));
                    product.setPrice(rs.getBigDecimal("price"));
                    product.setStock(rs.getInt("stock"));
                    product.setDescription(rs.getString("description"));
                    product.setCategoryId(rs.getInt("category_id"));
                    products.add(product);
                }
            }
        } catch (Exception e) {
            System.out.println("Lỗi khi lọc hàng theo hãng");
        }
        return products;
    }

    // loc sp con hang theo khoang gia
    public List<Product> findInStockByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
        List<Product> products = new ArrayList<>();
        String sql = "select * from products where stock>0 and price between ? and ? order by price asc";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setBigDecimal(1, minPrice);
            ps.setBigDecimal(2, maxPrice);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Product product = new Product();
                    product.setId(rs.getString("id"));
                    product.setName(rs.getString("name"));
                    product.setBrand(rs.getString("brand"));
                    product.setStorage(rs.getString("storage"));
                    product.setColor(rs.getString("color"));
                    product.setPrice(rs.getBigDecimal("price"));
                    product.setStock(rs.getInt("stock"));
                    product.setDescription(rs.getString("description"));
                    product.setCategoryId(rs.getInt("category_id"));
                    products.add(product);
                }
            }
        } catch (Exception e) {
            System.out.println("Loi khi loc theo gia");
        }
        return products;
    }

    // cap nhat stock moi cho sp = transaction connection
    public boolean updateStock(String productId, int newStock, Connection conn)throws SQLException {
        String sql = "update products set stock = ? where id = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, newStock);
            ps.setString(2, productId);

            return ps.executeUpdate() > 0;
        }
    }
}
