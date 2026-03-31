package com.ra.store.presentation;

import com.ra.store.model.User;
import com.ra.store.presentation.AdminManagement;
import com.ra.store.presentation.AuthManagement;
import com.ra.store.presentation.CustomerManagement;

import java.util.Scanner;

//  Dùng để hiển thị menu hệ thống, đăng ký, đăng nhập và phân quyền người dùng
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        AuthManagement authManagement = new AuthManagement();
        AdminManagement adminManagement = new AdminManagement();
        CustomerManagement customerManagement = new CustomerManagement();

        int choice = -1;

        do {
            System.out.println("\n===== SMARTPHONE STORE MANAGEMENT =====");
            System.out.println("1. Đăng ký");
            System.out.println("2. Đăng nhập");
            System.out.println("0. Thoát");
            System.out.print("Nhập lựa chọn: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        authManagement.register(scanner);
                        break;
                    case 2:
                        User user = authManagement.login(scanner);
                        if (user != null) {
                            if ("ADMIN".equalsIgnoreCase(user.getRole())) {
                                adminManagement.showAdminMenu(scanner);
                            } else if ("CUSTOMER".equalsIgnoreCase(user.getRole())) {
                                customerManagement.showCustomerMenu(scanner, user);
                            } else {
                                System.out.println("Role không hợp lệ");
                            }
                        }
                        break;
                    case 0:
                        System.out.println("Thoát chương trình");
                        break;
                    default:
                        System.out.println("Lựa chọn không hợp lệ");
                }
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số");
            }
        } while (choice != 0);
        scanner.close();
    }
}