package com.ra.store.presentation;

import java.util.Scanner;

// menu cho Admin
public class AdminManagement {
    private final CategoryManagement categoryManagement = new CategoryManagement();
    private final ProductManagement productManagement = new ProductManagement();
    private final OrderManagement orderManagement = new OrderManagement();
    public void showAdminMenu(Scanner sc){
        int choice=-1;

        do{
            System.out.println("\n===== ADMIN MENU =====");
            System.out.println("1. Quản lý danh mục");
            System.out.println("2. Quản lý sản phẩm");
            System.out.println("3. Quản lý đơn hàng");
            System.out.println("0. Đăng xuất");
            System.out.print("Nhập lựa chọn: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        categoryManagement.showCategoryMenu(sc);
                        break;
                    case 2:
                        productManagement.showProductMenu(sc);
                        break;
                    case 3:
                        orderManagement.showOrderMenu(sc);
                        break;
                    case 0:
                        System.out.println("Đăng xuất");
                        break;
                    default:
                        System.out.println("Lựa chọn không hợp lệ");
                }
            } catch (Exception e) {
                System.out.println("Nhập sai định dạng");
            }
        }while (choice!= 0);
    }
}
