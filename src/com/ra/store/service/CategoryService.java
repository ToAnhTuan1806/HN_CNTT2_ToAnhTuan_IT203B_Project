package com.ra.store.service;

import com.ra.store.DAO.CategoryDAO;
import com.ra.store.model.Category;

import java.util.List;

public class CategoryService {
    private final CategoryDAO categoryDAO= new CategoryDAO();

    public List<Category> getAllCategories(){
        return categoryDAO.findAll();
    }

    public boolean addCategory(Category category){
        return categoryDAO.insert(category);
    }

    public boolean updateCategory(Category category){
        return categoryDAO.update(category);
    }

    public boolean deleteCategory(int id){
        return categoryDAO.deleteById(id);

    }

    public Category getCategoryById(int id){
        return categoryDAO.findById(id);
    }

    public Category getCategoryByName(String name){
        return categoryDAO.findByName(name);
    }
}
