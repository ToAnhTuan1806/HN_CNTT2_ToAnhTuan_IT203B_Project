package com.ra.store.presentation;

import com.ra.store.model.User;
import com.ra.store.service.UserService;
import com.ra.store.util.InputValidator;

import java.util.Scanner;

// xu ly giao dien dky va dnhap
public class AuthManagement {
    private final UserService userService= new UserService();

    // dang nhap:
    public User login(Scanner sc) {
        System.out.println("\n ===== ĐĂNG NHẬP =====");
        String email;
        String password;

        // nhap email sai nhap lai luon
        while(true){
            System.out.print("Nhập email: ");
            email = sc.nextLine().trim();

            if(InputValidator.isEmpty(email)){
                System.out.println("Email không được để trống");
                continue;
            }
            if(!InputValidator.isValidEmail(email)){
                System.out.println("Email không hợp lệ");
                continue;
            }
            break;
        }

        // nhap mk sai nhap lai luon
        while(true){
            System.out.print("Nhập mật khẩu: ");
            password = sc.nextLine().trim();

            if(InputValidator.isEmpty(password)){
                System.out.println("Mật khẩu không được để trống");
                continue;
            }
            break;
        }

        User user = userService.login(email, password);
        if(user == null){
            System.out.println("Đăng nhập thất bại");
        }else {
            System.out.println("Đăng nhập thành công. Xin chào "+user.getFullName());
        }
        return user;
    }

    // dang ky tk CUSTOMER
    public void register(Scanner sc) {
        System.out.println("\n ===== ĐĂNG KÝ =====");

        String fullName;
        String email;
        String phone;
        String address;
        String password;

        while (true) {
            System.out.print("Nhập họ tên: ");
            fullName = sc.nextLine().trim();

            if (InputValidator.isEmpty(fullName)) {
                System.out.println("Họ tên không được để trống");
                continue;
            }
            break;
        }

        while (true) {
            System.out.print("Nhập email: ");
            email = sc.nextLine().trim();

            if (InputValidator.isEmpty(email)) {
                System.out.println("Email không được để trống");
                continue;
            }

            if (!InputValidator.isValidEmail(email)) {
                System.out.println("Email không hợp lệ");
                continue;
            }

            // ktra trung email ngay khi nhap
            if (userService.findByEmail(email) != null) {
                System.out.println("Email đã tồn tại, vui lòng thử email khác");
                continue;
            }
            break;
        }

        while (true) {
            System.out.print("Nhập số điện thoại: ");
            phone = sc.nextLine().trim();

            if (InputValidator.isEmpty(phone)) {
                System.out.println("Số điện thoại không được để trống");
                continue;
            }

            if (!InputValidator.isValidPhone(phone)) {
                System.out.println("Số điện thoại phải là 10 chữ số");
                continue;
            }
            break;
        }

        while (true) {
            System.out.print("Nhập địa chỉ: ");
            address = sc.nextLine().trim();

            if (InputValidator.isEmpty(address)) {
                System.out.println("Địa chỉ không được để trống");
                continue;
            }
            break;
        }

        while (true) {
            System.out.print("Nhập mật khẩu: ");
            password = sc.nextLine().trim();

            if (InputValidator.isEmpty(password)) {
                System.out.println("Mật khẩu không được để trống");
                continue;
            }
            break;
        }

        User user = new User();
        user.setFullName(fullName);
        user.setEmail(email);
        user.setPhone(phone);
        user.setAddress(address);
        user.setPassword(password);

        boolean result = userService.register(user);
        if(result){
            System.out.println("Đăng ký thành công");
        }else {
            System.out.println("Đăng ký thất bại");
        }
    }
}
