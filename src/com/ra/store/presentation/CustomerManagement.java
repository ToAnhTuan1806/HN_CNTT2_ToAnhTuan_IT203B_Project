package com.ra.store.presentation;

import com.ra.store.model.CartItem;
import com.ra.store.model.Order;
import com.ra.store.model.Product;
import com.ra.store.model.User;
import com.ra.store.service.OrderService;
import com.ra.store.service.ProductService;
import com.ra.store.util.InputValidator;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class CustomerManagement {
    private final ProductService productService = new ProductService();

    // Giỏ hàng tạm thời lưu trong RAM
    private final List<CartItem> cart = new ArrayList<>();
    private final OrderService orderService = new OrderService();

    public void showCustomerMenu(Scanner sc, User currentUser) {
        int choice = -1;
        do {
            System.out.println("\n===== CUSTOMER MENU =====");
            System.out.println("1. Xem sản phẩm còn hàng");
            System.out.println("2. Lọc sản phẩm theo hãng");
            System.out.println("3. Lọc sản phẩm theo giá");
            System.out.println("4. Thêm sản phẩm vào giỏ hàng");
            System.out.println("5. Xem giỏ hàng");
            System.out.println("6. Đặt hàng");
            System.out.println("7. Xem lịch sử đơn hàng");
            System.out.println("0. Đăng xuất");
            System.out.print("Nhập lựa chọn: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
                switch (choice) {
                    case 1:
                        displayProducts(productService.getAllInStockProducts());
                        break;
                    case 2:
                        filterByBrand(sc);
                        break;
                    case 3:
                        filterByPrice(sc);
                        break;
                    case 4:
                        addToCart(sc);
                        break;
                    case 5:
                        viewCart();
                        break;
                    case 6:
                        placeOrder(sc, currentUser);
                        break;
                    case 7:
                        viewOrderHistory(currentUser);
                        break;
                    case 0:
                        System.out.println("Đăng xuất");
                        break;
                    default:
                        System.out.println("Lựa chọn không hợp lệ");
                }
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số");
            }
        } while (choice != 0);
    }

    // hien thi sp con hang
    private void displayProducts(List<Product> products) {
        if (products.isEmpty()) {
            System.out.println("Không có sản phẩm nào");
            return;
        }

        System.out.println("\n===== DANH SÁCH SẢN PHẨM CÒN HÀNG =====");
        System.out.println("+------+----------------------+------------+----------+--------------+--------+------------+");
        System.out.printf("| %-4s | %-20s | %-10s | %-8s | %-12s | %-6s | %-10s |%n",
                "ID", "TÊN", "HÃNG", "MÀU", "DUNG LƯỢNG", "KHO", "GIÁ");
        System.out.println("+------+----------------------+------------+----------+--------------+--------+------------+");
        for (Product p : products) {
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
    }

    // loc theo hangx
    private void filterByBrand(Scanner sc) {
        String brand;

        while (true) {
            System.out.print("Nhập hãng cần lọc: ");
            brand = sc.nextLine().trim();

            if (InputValidator.isEmpty(brand)) {
                System.out.println("Hãng không được để trống");
                continue;
            }
            break;
        }
        List<Product> products = productService.getInStockProductsByBrand(brand);
        displayProducts(products);
    }

    // loc theo khoang gia (min - max)
    private void filterByPrice(Scanner sc) {
        String minInput;
        String maxInput;

        while (true) {
            System.out.print("Nhập giá thấp nhất: ");
            minInput = sc.nextLine().trim();

            if (!InputValidator.isPosDecThanZero(minInput)) {
                System.out.println("Giá thấp nhất phải > 0");
                continue;
            }
            break;
        }

        while (true) {
            System.out.print("Nhập giá cao nhất: ");
            maxInput = sc.nextLine().trim();

            if (!InputValidator.isPosDecThanZero(maxInput)) {
                System.out.println("Giá cao nhất phải > 0");
                continue;
            }

            BigDecimal min = new BigDecimal(minInput);
            BigDecimal max = new BigDecimal(maxInput);

            if (max.compareTo(min) < 0) {
                System.out.println("Giá cao nhất phải >= giá thấp nhất");
                continue;
            }

            List<Product> products = productService.getInStockProductsByPriceRange(min, max);
            displayProducts(products);
            break;
        }
    }

    // them sp vao gio hang
    private void addToCart(Scanner sc) {
        String productId;
        Product product;

        while (true) {
            System.out.print("Nhập mã sản phẩm muốn mua: ");
            productId = sc.nextLine().trim();

            if (InputValidator.isEmpty(productId)) {
                System.out.println("Mã sản phẩm không được để trống");
                continue;
            }

            product = productService.getProductById(productId);
            if (product == null) {
                System.out.println("Không tìm thấy sản phẩm");
                continue;
            }

            if (product.getStock() <= 0) {
                System.out.println("Sản phẩm đã hết hàng");
                continue;
            }
            break;
        }

        int quantity;

        while (true) {
            System.out.print("Nhập số lượng muốn mua: ");
            String quantityInput = sc.nextLine().trim();

            if (!InputValidator.isPosIntThanZero(quantityInput)) {
                System.out.println("Số lượng phải là số nguyên > 0");
                continue;
            }

            quantity = Integer.parseInt(quantityInput);
            if (quantity > product.getStock()) {
                System.out.println("Số lượng mua vượt quá số lượng tồn kho");
                continue;
            }
            break;
        }

        // neu sp da co trong gio hang thi cong don vao
        for (CartItem item : cart) {
            if (item.getProductId().equals(productId)) {
                int newQuantity = item.getQuantity() + quantity;

                if (newQuantity > product.getStock()) {
                    System.out.println("Tổng số lượng trong giỏ vượt quá tồn kho");
                    return;
                }

                item.setQuantity(newQuantity);
                System.out.println("Đã cập nhật số lượng trong giỏ hàng");
                return;
            }
        }

        CartItem cartItem = new CartItem(
                product.getId(),
                product.getName(),
                product.getPrice(),
                quantity
        );

        cart.add(cartItem);
        System.out.println("Thêm vào giỏ hàng thành công");
    }

    // xem gio hang
    private void viewCart() {
        if (cart.isEmpty()) {
            System.out.println("Giỏ hàng đang trống");
            return;
        }

        BigDecimal total = BigDecimal.ZERO;

        System.out.println("\n===== GIỎ HÀNG =====");
        System.out.println("+------+----------------------+----------------+----------+----------------+");
        System.out.printf("| %-4s | %-20s | %-14s | %-8s | %-14s |%n",
                "ID", "TÊN", "ĐƠN GIÁ", "SL", "TẠM TÍNH");
        System.out.println("+------+----------------------+----------------+----------+----------------+");

        for (CartItem item : cart) {
            System.out.printf("| %-4s | %-20s | %-14s | %-8d | %-14s |%n",
                    item.getProductId(),
                    formatText(item.getProductName(), 20),
                    item.getUnitPrice().toPlainString(),
                    item.getQuantity(),
                    item.getSubtotal().toPlainString());
            total = total.add(item.getSubtotal());
        }

        System.out.println("+------+----------------------+----------------+----------+----------------+");
        System.out.println("Tổng tiền tạm tính: " + total);
    }

    // ham phu
    private String formatText(String text, int maxLength) {
        if (text == null) return "";
        return text.length() > maxLength ? text.substring(0, maxLength - 3) + "..." : text;
    }

    // DAT HANG
    private void placeOrder(Scanner scanner, User currentUser) {
        if (cart.isEmpty()) {
            System.out.println("Gio hàng đang trống");
            return;
        }
        String shippingAddress;

        while (true) {
            System.out.print("Nhập địa chỉ giao hàng: ");
            shippingAddress = scanner.nextLine().trim();

            if (InputValidator.isEmpty(shippingAddress)) {
                System.out.println("Địa chỉ giao hàng không được để trống");
                continue;
            }
            break;
        }
        boolean result = orderService.placeOrder(currentUser.getId(), shippingAddress, cart);

        if (result) {
            System.out.println("Đặt hàng thành công");
            cart.clear();
        } else {
            System.out.println("Đặt hàng thất bại");
        }
    }

    // xem lich su dat hang
    private void viewOrderHistory(User currentUser) {
        List<Order> orders = orderService.getOrdersByUserId(currentUser.getId());

        if (orders.isEmpty()) {
            System.out.println("Bạn chưa có đơn hàng nào");
            return;
        }

        System.out.println("\n===== LỊCH SỬ ĐẶT HÀNG =====");
        System.out.println("+------+----------------+------------+----------------------+----------------------+---------------------+");
        System.out.printf("| %-4s | %-14s | %-10s | %-20s | %-20s | %-19s |%n",
                "ID", "TỔNG TIỀN", "TRẠNG THÁI","SẢN PHẨM", "ĐỊA CHỈ GIAO HÀNG", "NGÀY TẠO");
        System.out.println("+------+----------------+------------+----------------------+----------------------+---------------------+");
        for (Order order : orders) {
            System.out.printf("| %-4d | %-14s | %-10s | %-20s | %-20s | %-19s |%n",
                    order.getId(),
                    order.getTotalAmount().toPlainString(),
                    order.getStatus(),
                    formatText(order.getProductNames(),20),
                    formatText(order.getShippingAddress(), 20),
                    order.getCreatedAt() == null ? "" : order.getCreatedAt().toString().replace("T", " "));
        }
        System.out.println("+------+----------------+------------+----------------------+----------------------+---------------------+");
    }
}