package com.ra.store.service;

import com.ra.store.DAO.OrderDAO;
import com.ra.store.DAO.OrderDetailDAO;
import com.ra.store.DAO.ProductDAO;
import com.ra.store.model.CartItem;
import com.ra.store.model.Order;
import com.ra.store.model.OrderDetail;
import com.ra.store.model.Product;
import com.ra.store.util.DBConnection;

import java.math.BigDecimal;
import java.sql.Connection;
import java.util.Collection;
import java.util.List;

public class OrderService {
    private final OrderDAO orderDAO=new OrderDAO();
    private final OrderDetailDAO orderDetailDAO=new OrderDetailDAO();
    private final ProductDAO productDAO=new ProductDAO();

    /*
    Dat hang = transaction:
        1. ktra ton kho
        2. tao order
        3. tao order_details
        4. tru stock
        5. commit neu tat ca thanh cong, rollback neu co loi
     */
    public boolean placeOrder(int userId, String shippingAddress, List<CartItem> cart) {
        if (cart == null || cart.isEmpty()) {
            System.out.println("Giỏ hàng đang trống");
            return false;
        }
        Connection conn = null;
        try{
            conn = DBConnection.getConnection();
            if (conn == null) {
                System.out.println("Không thể kết nối database");
                return false;
            }
            conn.setAutoCommit(false);
            BigDecimal totalAmount = BigDecimal.ZERO;

            // B1: ktra ton kho con hang k
            for (CartItem item : cart) {
                Product product = productDAO.findById(item.getProductId());
                if (product == null) {
                    throw new RuntimeException("Sản phẩm không tồn tại: " + item.getProductId());
                }

                if (product.getStock() < item.getQuantity()) {
                    throw new RuntimeException("Sản phẩm " + product.getName() + " không đủ số lượng trong kho");
                }
                totalAmount = totalAmount.add(item.getSubtotal());
            }

            // B2: tao don hang
            Order order = new Order();
            order.setUserId(userId);
            order.setTotalAmount(totalAmount);
            order.setStatus("PENDING");
            order.setShippingAddress(shippingAddress);

            int orderId = orderDAO.insert(order, conn);

            if (orderId == -1) {
                throw new RuntimeException("Không thể tạo đơn hàng");
            }

            // B3 + B4: tao chi tiet don hang va tru ton kho
            for (CartItem item : cart) {
                Product product = productDAO.findById(item.getProductId());

                OrderDetail detail = new OrderDetail();
                detail.setOrderId(orderId);
                detail.setProductId(item.getProductId());
                detail.setQuantity(item.getQuantity());
                detail.setUnitPrice(item.getUnitPrice());
                detail.setSubtotal(item.getSubtotal());

                boolean detailResult = orderDetailDAO.insert(detail, conn);
                if (!detailResult) {
                    throw new RuntimeException("Không thể tạo chi tiết đơn hàng");
                }

                int newStock = product.getStock() - item.getQuantity();
                boolean stockResult = productDAO.updateStock(product.getId(), newStock, conn);

                if (!stockResult) {
                    throw new RuntimeException("Không thể cập nhật tồn kho");
                }
            }
            // B5: commit
            conn.commit();
            return true;

        } catch (Exception e) {
            try {
                if (conn != null) {
                    conn.rollback();
                }
            } catch (Exception rollbackEx) {
                System.out.println("Lỗi rollback: " + rollbackEx.getMessage());
            }

            System.out.println("Đặt hàng thất bại");
            return false;

        } finally {
            try {
                if (conn != null) {
                    conn.setAutoCommit(true);
                    conn.close();
                }
            } catch (Exception e) {
                System.out.println("Lỗi đóng connection");
            }
        }
    }


    // xem lich su don hang ca nhan
    public List<Order> getOrdersByUserId(int userId) {
        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                throw new RuntimeException("Không thể kết nối database");
            }
            return orderDAO.findByUserId(userId, conn);
        } catch (Exception e) {
            System.out.println("Lỗi khi lấy lịch sử đơn hàng");
        }
        return List.of();
    }

    // lay toan bo don hang trong he thong (danh cho admin)
    public List<Order> getAllOrders() {
        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                throw new RuntimeException("Không thể kết nối database");
            }

            return orderDAO.findAll(conn);

        } catch (Exception e) {
            System.out.println("Loi khi lay danh sach don hang");
        }

        return List.of();
    }

    // tim don hang theo id
    public Order getOrderById(int orderId) {
        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                throw new RuntimeException("Không thể kết nối database");
            }
            return orderDAO.findById(orderId, conn);
        } catch (Exception e) {
            System.out.println("Lỗi khi tìm đơn hàng");
        }
        return null;
    }


    // cap nhat trang thai don hang theo luong
    public boolean updateOrderStatus(int orderId, String newStatus) {
        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                throw new RuntimeException("Không thể kết nối database");
            }

            Order order = orderDAO.findById(orderId, conn);
            if (order == null) {
                System.out.println("Không tìm thấy đơn hàng");
                return false;
            }
            String currentStatus = order.getStatus();

            // chan neu da giao hang
            if ("DELIVERED".equalsIgnoreCase(currentStatus)) {
                System.out.println("Đơn hàng đã giao thành công, không thể cập nhật");
                return false;
            }

            boolean isValid = false;

            // PENDING -> SHIPPING hoặc CANCELLED
            if ("PENDING".equalsIgnoreCase(currentStatus)) {
                if ("SHIPPING".equalsIgnoreCase(newStatus) ||
                        "CANCELLED".equalsIgnoreCase(newStatus)) {
                    isValid = true;
                }
            }
            // SHIPPING -> DELIVERED
            else if ("SHIPPING".equalsIgnoreCase(currentStatus)) {
                if ("DELIVERED".equalsIgnoreCase(newStatus)) {
                    isValid = true;
                }
            }

            if (!isValid) {
                System.out.println("Không thể chuyển trạng thái từ " + currentStatus + " sang " + newStatus);
                return false;
            }
            return orderDAO.updateStatus(orderId, newStatus, conn);
        } catch (Exception e) {
            System.out.println("Lỗi khi cập nhật trạng thái đơn hàng");
        }
        return false;
    }
}
