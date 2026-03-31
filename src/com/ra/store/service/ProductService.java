package com.ra.store.service;

import com.ra.store.DAO.ProductDAO;
import com.ra.store.model.Product;

import java.math.BigDecimal;
import java.util.List;

// xu ly nghiep vu sp
public class ProductService {
    private final ProductDAO productDAO= new ProductDAO();
    // lay toan bo sp
    public List<Product> getAllProducts() {
        return productDAO.findAll();
    }

    // lay sp theo ma sp
    public Product getProductById(String id){
        return productDAO.findById(id);
    }

    // tim sp theo ten
    public List<Product> searchProductsByName(String keyword){
        return productDAO.findByName(keyword);
    }

    // them sp moi
    public boolean addProduct(Product product){
        Product existingProduct = productDAO.findById(product.getId());
        if(existingProduct != null){
            System.out.println("Mã sản phẩm đã tồn tại");
            return false;
        }
        return productDAO.insert(product);
    }

    // cap nhat thong tin sp
    public boolean updateProduct(Product product){
        return productDAO.update(product);
    }

    // xoa sp theo id
    public boolean deleteProduct(String id){
        return productDAO.deleteById(id);
    }

    // lay ds sp theo gia tang dan
    public List<Product> sortByPriceAsc(){
        return productDAO.sortByPriceAsc();
    }

    // lay ds sp theo gia giam dan
    public List<Product> sortByPriceDesc(){
        return productDAO.sortByPriceDesc();
    }

    // ktr danh muc con sp k
    public boolean existsByCategoryId(int categoryId) {
        return productDAO.existsByCategoryId(categoryId);
    }

    // dem slg sp thuoc 1 dmuc
    public int countByCategoryId(int categoryId) {
        return productDAO.countByCategoryId(categoryId);
    }

    // lay ds sp con hang
    public List<Product> getAllInStockProducts(){
        return productDAO.findAllInStock();
    }

    // loc sp con hang theo hangx
    public List<Product> getInStockProductsByBrand(String brand) {
        return productDAO.findInStockByBrand(brand);
    }

    // loc sp con hang theo gia
    public List<Product> getInStockProductsByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
        return productDAO.findInStockByPriceRange(minPrice, maxPrice);
    }
}
