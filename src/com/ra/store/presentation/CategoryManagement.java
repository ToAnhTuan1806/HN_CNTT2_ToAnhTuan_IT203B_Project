package com.ra.store.presentation;

import com.ra.store.model.Category;
import com.ra.store.service.CategoryService;
import com.ra.store.service.ProductService;
import com.ra.store.util.InputValidator;

import java.util.List;
import java.util.Scanner;

public class CategoryManagement {
    private final CategoryService categoryService= new CategoryService();
    private final ProductService productService= new ProductService();
    public void showCategoryMenu(Scanner sc){
        int choice=-1;
        do {
            System.out.println("\n===== QUẢN LÝ DANH MỤC =====");
            System.out.println("1. Xem danh sách danh mục");
            System.out.println("2. Thêm danh mục");
            System.out.println("3. Sửa danh mục");
            System.out.println("4. Xoá danh mục");
            System.out.println("0. Quay lại");
            System.out.print("Nhập lựa chọn: ");

            try {
                choice= Integer.parseInt(sc.nextLine());
                switch (choice) {
                    case 1:
                        displayCategories();
                        break;
                    case 2:
                        addCategory(sc);
                        break;
                    case 3:
                        updateCategory(sc);
                        break;
                    case 4:
                        deleteCategory(sc);
                        break;
                    case 0:
                        System.out.println("Quay lại menu trước");
                        break;
                    default:
                        System.out.println("Lựa chọn không hợp lệ");
                }
            }catch(NumberFormatException e){
                System.out.println("Vui lòng nhập số");
            }
        }while (choice!=0);
    }

    // hien thi danh muc
    private void displayCategories() {
        List<Category> categories = categoryService.getAllCategories();
        if (categories.isEmpty()) {
            System.out.println("Không có danh mục nào");
            return;
        }

        // in bang
        System.out.println("\n----- DANH SÁCH DANH MỤC -----");
        System.out.println("+-----+----------------------+------------------------------------------+");
        System.out.printf("| %-3s | %-20s | %-40s |%n", "ID", "TÊN HÀNG", "MÔ TẢ");
        System.out.println("+-----+----------------------+------------------------------------------+");
        for (Category category : categories) {
            System.out.printf("| %-3d | %-20s | %-40s |%n",
                    category.getId(),
                    category.getName(),
                    category.getDescription());
        }
        System.out.println("+-----+----------------------+------------------------------------------+");

    }

    // them danh muc
    private void addCategory(Scanner sc) {
        String name;
        String description;

        while (true) {
            System.out.print("Nhập tên danh mục: ");
            name = sc.nextLine().trim();

            if (name.isEmpty()) {
                System.out.println("Tên danh mục không được để trống");
                continue;
            }

            Category existedCategory = categoryService.getCategoryByName(name);
            if(existedCategory!=null){
                System.out.println("Tên danh mục đã tồn tại");
                continue;
            }
            break;
        }

        while (true) {
            System.out.print("Nhập mô tả: ");
            description = sc.nextLine().trim();

            if (description.isEmpty()) {
                System.out.println("Mô tả không được để trống");
                continue;
            }
            break;
        }

        Category category = new Category();
        category.setName(name);
        category.setDescription(description);

        boolean result = categoryService.addCategory(category);

        if (result) {
            System.out.println("Thêm danh mục thành công");
        } else {
            System.out.println("Thêm danh mục thất bại");
        }
    }

    // sua danh muc
    private void updateCategory(Scanner sc) {
        int id;
        String newName;
        String newDescription;
        Category oldCategory;

        while (true) {
            System.out.print("Nhập id danh mục cần sửa: ");
            String inputId = sc.nextLine().trim();

            if (inputId.isEmpty()) {
                System.out.println("Id không được để trống");
                continue;
            }

            if (!InputValidator.isPositiveInteger(inputId)) {
                System.out.println("Id phải là số nguyên dương");
                continue;
            }

            id = Integer.parseInt(inputId);
            oldCategory = categoryService.getCategoryById(id);
            if (oldCategory == null) {
                System.out.println("Không tìm thấy danh mục");
                continue;
            }
            break;
        }

        while (true) {
            System.out.print("Nhập tên mới: ");
            newName = sc.nextLine().trim();

            if (newName.isEmpty()) {
                System.out.println("Tên danh mục không được để trống");
                continue;
            }

            Category existingCategory = categoryService.getCategoryByName(newName);
            if (existingCategory != null && existingCategory.getId() != id) {
                System.out.println("Tên danh mục đã tồn tại");
                continue;
            }
            break;
        }

        while (true) {
            System.out.print("Nhập mô tả mới: ");
            newDescription = sc.nextLine().trim();

            if (newDescription.isEmpty()) {
                System.out.println("Mô tả không được để trống");
                continue;
            }
            break;
        }

        oldCategory.setName(newName);
        oldCategory.setDescription(newDescription);

        boolean result = categoryService.updateCategory(oldCategory);

        if (result) {
            System.out.println("Cập nhật danh mục thành công");
        } else {
            System.out.println("Cập nhật danh mục thất bại");
        }

    }

    // xoa danh muc theo id
    private void deleteCategory(Scanner sc) {
        int id;
        Category category;

        while (true) {
            System.out.print("Nhập id danh mục cần xoá: ");
            String inputId = sc.nextLine().trim();

            if (inputId.isEmpty()) {
                System.out.println("Id không được để trống");
                continue;
            }

            if (!InputValidator.isPositiveInteger(inputId)) {
                System.out.println("Id phải là số nguyên dương");
                continue;
            }

            id=Integer.parseInt(inputId);
            category = categoryService.getCategoryById(id);
            if (category == null) {
                System.out.println("Không tim thấy danh mục");
                continue;
            }
            break;
        }

        // ktra danh muc con sp k
        int productCount= productService.countByCategoryId(id);
        if(productCount>0){
            System.out.println("Không thể xoá danh mục này");
            System.out.println("Danh mục \"" + category.getName() + "\" hiện còn " + productCount + " sản phẩm");
            System.out.println("Vui lòng xoá hoặc chuyển sản phẩm sang danh mục khác trước");
            return;
        }

        boolean result = categoryService.deleteCategory(id);

        if (result) {
            System.out.println("Xoá danh mục thành công (đã đánh dấu xoá)");
        } else {
            System.out.println("Xoá danh mục thất bại");
        }
    }
}
