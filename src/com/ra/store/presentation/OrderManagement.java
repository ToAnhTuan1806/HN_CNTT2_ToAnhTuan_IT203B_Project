package com.ra.store.presentation;

import com.ra.store.model.Order;
import com.ra.store.service.OrderService;
import com.ra.store.util.InputValidator;

import java.util.List;
import java.util.Scanner;

public class OrderManagement {
    private final OrderService orderService = new OrderService();

    public void showOrderMenu(Scanner sc) {
        int choice = -1;
        do {
            System.out.println("\n===== QUẢN LÝ ĐƠN HÀNG =====");
            System.out.println("1. Hiển thị toàn bộ đơn hàng");
            System.out.println("2. Cập nhật trạng thái đơn hàng");
            System.out.println("0. Quay lại");
            System.out.print("Nhập lựa chọn: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
                switch (choice) {
                    case 1:
                        displayAllOrders();
                        break;
                    case 2:
                        updateOrderStatus(sc);
                        break;
                    case 0:
                        System.out.println("Quay lại");
                        break;
                    default:
                        System.out.println("Lựa chọn không hợp lệ");
                }
            } catch (Exception e) {
                System.out.println("Nhập sai định dạng");
            }
        } while (choice != 0);
    }

    // hien thi toan bo don hang
    private void displayAllOrders() {
        List<Order> orders = orderService.getAllOrders();
        if (orders.isEmpty()) {
            System.out.println("Không có đơn hàng nào");
            return;
        }
        System.out.println("\n===== DANH SÁCH ĐƠN HÀNG TOÀN HỆ THỐNG =====");
        System.out.println("+------+----------------------+----------------------+----------------+------------+----------------------+---------------------+");
        System.out.printf("| %-4s | %-20s | %-20s | %-14s | %-10s | %-20s | %-19s |%n",
                "ID", "TÊN KHÁCH HÀNG", "SẢN PHẨM", "TỔNG TIỀN", "TRẠNG THÁI", "ĐỊA CHỈ GIAO HÀNG", "NGÀY TẠO");
        System.out.println("+------+----------------------+----------------------+----------------+------------+----------------------+---------------------+");

        for (Order order : orders) {
            System.out.printf("| %-4d | %-20s | %-20s | %-14s | %-10s | %-20s | %-19s |%n",
                    order.getId(),
                    formatText(order.getCustomerName(), 20),
                    formatText(order.getProductNames(), 20),
                    order.getTotalAmount().toPlainString(),
                    order.getStatus(),
                    formatText(order.getShippingAddress(), 20),
                    order.getCreatedAt() == null ? "" : order.getCreatedAt().toString().replace("T", " "));
        }
        System.out.println("+------+----------------------+----------------------+----------------+------------+----------------------+---------------------+");
    }


    // cap nhat trang thai don hang
    private void updateOrderStatus(Scanner sc) {
        int orderId;
        Order order;

        while (true) {
            System.out.print("Nhập mã đơn hàng cần cập nhật: ");
            String input = sc.nextLine().trim();

            if (!InputValidator.isPosIntThanZero(input)) {
                System.out.println("Mã đơn hàng phải là số nguyên dương > 0");
                continue;
            }

            orderId = Integer.parseInt(input);
            order = orderService.getOrderById(orderId);

            if (order == null) {
                System.out.println("Không tìm thấy đơn hàng");
                continue;
            }
            break;
        }
        System.out.println("Trạng thái hiện tại: " + order.getStatus());

        String newStatus;
        while (true) {
            System.out.print("Nhập trạng thái mới (SHIPPING / DELIVERED / CANCELLED): ");
            newStatus = sc.nextLine().trim().toUpperCase();

            if (!"SHIPPING".equals(newStatus) && !"DELIVERED".equals(newStatus) && !"CANCELLED".equals(newStatus)) {
                System.out.println("Chỉ được nhập SHIPPING, DELIVERED hoặc CANCELLED");
                continue;
            }
            break;
        }
        boolean result = orderService.updateOrderStatus(orderId, newStatus);

        if (result) {
            System.out.println("Cập nhật trạng thái thành công");
        } else {
            System.out.println("Cập nhật trạng thái thất bại");
        }
    }

    // ham phu cat chuoi neu qua dai
    private String formatText(String text, int maxLength) {
        if (text == null) return "";
        return text.length() > maxLength ? text.substring(0, maxLength - 3) + "..." : text;
    }
}