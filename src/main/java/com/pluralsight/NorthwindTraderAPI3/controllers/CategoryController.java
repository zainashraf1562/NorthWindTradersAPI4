package com.pluralsight.NorthwindTraderAPI3.controllers;

import com.pluralsight.NorthwindTraderAPI3.dao.interfaces.ICategoryDAO;
import com.pluralsight.NorthwindTraderAPI3.model.Category;
import com.pluralsight.NorthwindTraderAPI3.dao.implement.JdbcCategoryDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class CategoryController {
    private final ICategoryDAO JdbcCategoryDao;

    @Autowired
    public CategoryController(ICategoryDAO JdbcCategoryDao) {
        this.JdbcCategoryDao = JdbcCategoryDao;
    }

    @RequestMapping(path = "/categories", method = RequestMethod.GET)
    public List<Category> getAllCategories(){
        return JdbcCategoryDao.getAllCategories();
    }

    @RequestMapping(path = "/categories/{categoryID}", method = RequestMethod.GET)
    public Category getCategoryById(@PathVariable int categoryID) {
        return JdbcCategoryDao.getCategoryById(categoryID);
    }
}
