package com.ra.store.presentation;

import com.ra.store.model.Product;
import com.ra.store.service.CategoryService;
import com.ra.store.service.ProductService;
import com.ra.store.util.InputValidator;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// giao dien quan ly sp cho Admin
public class ProductManagement {
    private final ProductService productService = new ProductService();
    private final CategoryService categoryService = new CategoryService();

    public void showProductMenu(Scanner sc) {
        int choice = -1;
        do {
            System.out.println("\n===== QUẢN LÝ SẢN PHẨM =====");
            System.out.println("1. Hiển thị danh sách sản phẩm");
            System.out.println("2. Thêm mới sản phẩm");
            System.out.println("3. Sửa sản phẩm");
            System.out.println("4. Xoá sản phẩm");
            System.out.println("5. Tìm kiếm sản phẩm theo tên");
            System.out.println("6. Tìm kiếm sản phẩm theo mã");
            System.out.println("7. Sắp xếp giá tăng dần");
            System.out.println("8. Sắp xếp giá giảm dần");
            System.out.println("0. Quay lại");
            System.out.print("Nhập lựa chọn: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        displayProductsWithPagination(sc, productService.getAllProducts());
                        break;
                    case 2:
                        addProduct(sc);
                        break;
                    case 3:
                        updateProduct(sc);
                        break;
                    case 4:
                        deleteProduct(sc);
                        break;
                    case 5:
                        searchProductByName(sc);
                        break;
                    case 6:
                        searchProductById(sc);
                        break;
                    case 7:
                        displayProductsWithPagination(sc, productService.sortByPriceAsc());
                        break;
                    case 8:
                        displayProductsWithPagination(sc, productService.sortByPriceDesc());
                        break;
                    case 0:
                        System.out.println("Quay lại");
                        break;
                    default:
                        System.out.println("Lựa chọn không hợp lệ");
                }
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số");
            }
        } while (choice != 0);
    }

    // hien thi ds sp co phan trang
    private void displayProductsWithPagination(Scanner sc, List<Product> products) {
        if (products.isEmpty()) {
            System.out.println("Không có sản phẩm nào");
            return;
        }

        final int pageSize = 5;
        int totalPages = (int) Math.ceil((double) products.size() / pageSize);
        int currentPage = 1;

        while (true) {
            int start = (currentPage - 1) * pageSize;
            int end = Math.min(start + pageSize, products.size());

            System.out.println("\n===== DANH SÁCH SẢN PHẨM - TRANG " + currentPage + "/" + totalPages + " =====");
            System.out.println("+------+----------------------+------------+----------+--------------+--------+------------+");
            System.out.printf("| %-4s | %-20s | %-10s | %-8s | %-12s | %-6s | %-10s |%n",
                    "ID", "TÊN", "HÃNG", "MÀU", "DUNG LƯỢNG", "KHO", "GIÁ");
            System.out.println("+------+----------------------+------------+----------+--------------+--------+------------+");

            for (int i = start; i < end; i++) {
                Product p = products.get(i);
                System.out.printf("| %-4s | %-20s | %-10s | %-8s | %-12s | %-6d | %-10s |%n",
                        p.getId(),
                        formatText(p.getName(), 20),
                        formatText(p.getBrand(), 10),
                        formatText(p.getColor(), 8),
                        formatText(p.getStorage(), 12),
                        p.getStock(),
                        p.getPrice().toPlainString());
            }

            System.out.println("+------+----------------------+------------+----------+--------------+--------+------------+");
            System.out.println("N: Trang tiếp | P: Trang trước | 0: Thoát");

            String action = sc.nextLine().trim().toUpperCase();

            if ("N".equals(action)) {
                if (currentPage < totalPages) {
                    currentPage++;
                } else {
                    System.out.println("Đang ở trang cuối");
                }
            } else if ("P".equals(action)) {
                if (currentPage > 1) {
                    currentPage--;
                } else {
                    System.out.println("Đang ở trang đầu");
                }
            } else if ("0".equals(action)) {
                break;
            } else {
                System.out.println("Lựa chọn không hợp lệ");
            }
        }
    }

    // ham giup cat bot chuoi neu qua dai (giup bang console k bi vo cột)
    private String formatText(String text, int maxLength) {
        if (text == null) return "";
        return text.length() > maxLength ? text.substring(0, maxLength - 3) + "..." : text;
    }


    // THEM MOI SP
    private void addProduct(Scanner sc) {
        String id;
        String name;
        String brand;
        String storage;
        String color;
        String priceInput;
        String stockInput;
        String description;
        String categoryIdInput;

        while (true) {
            System.out.print("Nhập mã sản phẩm: ");
            id = sc.nextLine().trim();
            if (InputValidator.isEmpty(id)) {
                System.out.println("Mã sản phẩm không được để trống");
                continue;
            }

            if (productService.getProductById(id) != null) {
                System.out.println("Mã sản phẩm đã tồn tại");
                continue;
            }
            break;
        }

        while (true) {
            System.out.print("Nhập tên sản phẩm: ");
            name = sc.nextLine().trim();
            if (InputValidator.isEmpty(name)) {
                System.out.println("Tên sản phẩm không được để trống");
                continue;
            }
            break;
        }

        while (true) {
            System.out.print("Nhập hãng sản xuất: ");
            brand = sc.nextLine().trim();
            if (InputValidator.isEmpty(brand)) {
                System.out.println("Hãng sản xuất không được để trống");
                continue;
            }
            break;
        }

        while (true) {
            System.out.print("Nhập dung lượng: ");
            storage = sc.nextLine().trim();
            if (InputValidator.isEmpty(storage)) {
                System.out.println("Dung lượng không được để trống");
                continue;
            }
            break;
        }

        while (true) {
            System.out.print("Nhập màu sắc: ");
            color = sc.nextLine().trim();
            if (InputValidator.isEmpty(color)) {
                System.out.println("Màu sắc không được để trống");
                continue;
            }
            break;
        }

        while (true) {
            System.out.print("Nhập giá bán: ");
            priceInput = sc.nextLine().trim();
            if (!InputValidator.isPosDecThanZero(priceInput)) {
                System.out.println("Giá phải là số > 0");
                continue;
            }
            break;
        }

        while (true) {
            System.out.print("Nhập số lượng kho: ");
            stockInput = sc.nextLine().trim();
            if (!InputValidator.isPosIntThanZero(stockInput)) {
                System.out.println("Số lượng kho phải là số nguyên > 0");
                continue;
            }
            break;
        }

        while (true) {
            System.out.print("Nhập mô tả: ");
            description = sc.nextLine().trim();
            if (InputValidator.isEmpty(description)) {
                System.out.println("Mô tả không được để trống");
                continue;
            }
            break;
        }

        while (true) {
            System.out.print("Nhập mã danh mục: ");
            categoryIdInput = sc.nextLine().trim();

            if (!InputValidator.isPosIntThanZero(categoryIdInput)) {
                System.out.println("Mã danh mục phải là số nguyên > 0");
                continue;
            }

            int categoryId = Integer.parseInt(categoryIdInput);
            if (categoryService.getCategoryById(categoryId) == null) {
                System.out.println("Mã danh mục không tồn tại");
                continue;
            }
            break;
        }

        Product product = new Product();
        product.setId(id);
        product.setName(name);
        product.setBrand(brand);
        product.setStorage(storage);
        product.setColor(color);
        product.setPrice(new BigDecimal(priceInput));
        product.setStock(Integer.parseInt(stockInput));
        product.setDescription(description);
        product.setCategoryId(Integer.parseInt(categoryIdInput));

        boolean result = productService.addProduct(product);

        if (result) {
            System.out.println("Thêm sản phẩm thành công");
        } else {
            System.out.println("Thêm sản phẩm thất bại");
        }
    }


    // CAP NHAT SP
    // ko cho sua id, hien thi tt cu trc khi sua
    private void updateProduct(Scanner sc) {
        Product oldProduct;
        String id;

        while (true) {
            System.out.print("Nhập mã sản phẩm cần sửa: ");
            id = sc.nextLine().trim();

            if (InputValidator.isEmpty(id)) {
                System.out.println("Mã sản phẩm không được để trống");
                continue;
            }

            oldProduct = productService.getProductById(id);
            if (oldProduct == null) {
                System.out.println("Không tìm thấy sản phẩm");
                continue;
            }

            break;
        }

        System.out.println("\n===== THÔNG TIN SẢN PHẨM CŨ =====");
        System.out.println("ID: " + oldProduct.getId());
        System.out.println("Tên: " + oldProduct.getName());
        System.out.println("Hãng: " + oldProduct.getBrand());
        System.out.println("Dung lượng: " + oldProduct.getStorage());
        System.out.println("Màu sắc: " + oldProduct.getColor());
        System.out.println("Giá: " + oldProduct.getPrice());
        System.out.println("Kho: " + oldProduct.getStock());
        System.out.println("Mô tả: " + oldProduct.getDescription());
        System.out.println("Mã danh mục: " + oldProduct.getCategoryId());

        String name;
        String brand;
        String storage;
        String color;
        String priceInput;
        String stockInput;
        String description;
        String categoryIdInput;

        while (true) {
            System.out.print("Nhập tên mới: ");
            name = sc.nextLine().trim();
            if (InputValidator.isEmpty(name)) {
                System.out.println("Tên sản phẩm không được để trống");
                continue;
            }
            break;
        }

        while (true) {
            System.out.print("Nhập hãng mới: ");
            brand = sc.nextLine().trim();
            if (InputValidator.isEmpty(brand)) {
                System.out.println("Hãng sản xuất không được để trống");
                continue;
            }
            break;
        }

        while (true) {
            System.out.print("Nhập dung lượng mới: ");
            storage = sc.nextLine().trim();
            if (InputValidator.isEmpty(storage)) {
                System.out.println("Dung lượng không được để trống");
                continue;
            }
            break;
        }

        while (true) {
            System.out.print("Nhập màu mới: ");
            color = sc.nextLine().trim();
            if (InputValidator.isEmpty(color)) {
                System.out.println("Màu sắc không được để trống");
                continue;
            }
            break;
        }

        while (true) {
            System.out.print("Nhập giá mới: ");
            priceInput = sc.nextLine().trim();
            if (!InputValidator.isPosDecThanZero(priceInput)) {
                System.out.println("Giá phải là số > 0");
                continue;
            }
            break;
        }

        while (true) {
            System.out.print("Nhập số lượng kho mới: ");
            stockInput = sc.nextLine().trim();
            if (!InputValidator.isPosIntThanZero(stockInput)) {
                System.out.println("Số lượng tồn kho phải là số nguyên > 0");
                continue;
            }
            break;
        }

        while (true) {
            System.out.print("Nhập mô tả mới: ");
            description = sc.nextLine().trim();
            if (InputValidator.isEmpty(description)) {
                System.out.println("Mô tả không được để trống");
                continue;
            }
            break;
        }

        while (true) {
            System.out.print("Nhập mã danh mục mới: ");
            categoryIdInput = sc.nextLine().trim();

            if (!InputValidator.isPosIntThanZero(categoryIdInput)) {
                System.out.println("Mã danh mục phải là số nguyên > 0");
                continue;
            }

            int categoryId = Integer.parseInt(categoryIdInput);
            if (categoryService.getCategoryById(categoryId) == null) {
                System.out.println("Mã danh mục không tồn tại");
                continue;
            }

            break;
        }

        oldProduct.setName(name);
        oldProduct.setBrand(brand);
        oldProduct.setStorage(storage);
        oldProduct.setColor(color);
        oldProduct.setPrice(new BigDecimal(priceInput));
        oldProduct.setStock(Integer.parseInt(stockInput));
        oldProduct.setDescription(description);
        oldProduct.setCategoryId(Integer.parseInt(categoryIdInput));

        boolean result = productService.updateProduct(oldProduct);

        if (result) {
            System.out.println("Cập nhật sản phẩm thành công");
        } else {
            System.out.println("Cập nhật sản phẩm thất bại");
        }
    }


    // XOA SP co xac nhan y/n
    private void deleteProduct(Scanner scanner) {
        Product product;
        String id;
        while (true) {
            System.out.print("Nhập mã sản phẩm cần xóa: ");
            id = scanner.nextLine().trim();

            if (InputValidator.isEmpty(id)) {
                System.out.println("Mã sản phẩm không được để trống");
                continue;
            }
            product = productService.getProductById(id);
            if (product == null) {
                System.out.println("Không tìm thấy sản phẩm");
                continue;
            }

            break;
        }

        while (true) {
            System.out.print("Bạn có chắc chắn muốn xóa? (Y/N): ");
            String confirm = scanner.nextLine().trim().toUpperCase();

            if ("Y".equals(confirm)) {
                boolean result = productService.deleteProduct(id);
                if (result) {
                    System.out.println("Xóa sản phẩm thành công");
                } else {
                    System.out.println("Xóa sản phẩm thất bại");
                }
                break;
            } else if ("N".equals(confirm)) {
                System.out.println("Đã hủy thao tác xóa");
                break;
            } else {
                System.out.println("Vui lòng nhập Y hoặc N");
            }
        }
    }


    // TIM KIEM SP THEO TEN
    private void searchProductByName(Scanner sc) {
        String keyword;
        while (true) {
            System.out.print("Nhập tên sản phẩm cần tìm: ");
            keyword = sc.nextLine().trim();
            if (InputValidator.isEmpty(keyword)) {
                System.out.println("Từ khóa tìm kiếm không được để trống");
                continue;
            }
            break;
        }

        List<Product> products = productService.searchProductsByName(keyword);

        if (products.isEmpty()) {
            System.out.println("Không tìm thấy sản phẩm nào");
        } else {
            displayProductsWithPagination(sc, products);
        }
    }

    // TIM KIEM SP THEO ID
    public void searchProductById(Scanner sc){
        String id;
        Product product;

        while (true) {
            System.out.print("Nhập mã sản phẩm cần tìm: ");
            id=sc.nextLine().trim();

            if (InputValidator.isEmpty(id)) {
                System.out.println("Mã sản phẩm không được để trống");
                continue;
            }

            product=productService.getProductById(id);

            if (product == null) {
                System.out.println("Không tìm thấy sản phẩm");
                continue;
            }
            break;
        }
        List<Product> list=new ArrayList<>();
        list.add(product);
        displayProductsWithPagination(sc, list);
    }
}
