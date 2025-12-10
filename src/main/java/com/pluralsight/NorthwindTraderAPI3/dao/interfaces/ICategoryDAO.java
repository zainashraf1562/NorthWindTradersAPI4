package com.pluralsight.NorthwindTraderAPI3.dao.interfaces;

import com.pluralsight.NorthwindTraderAPI3.model.Category;

import java.util.List;

public interface ICategoryDAO {
    public List<Category> getAllCategories();

    public Category getCategoryById(int categoryId);
}
