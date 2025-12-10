package com.pluralsight.NorthwindTraderAPI3.controllers;

import com.pluralsight.NorthwindTraderAPI3.dao.interfaces.IProductDAO;
import com.pluralsight.NorthwindTraderAPI3.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class ProductController {

    private final IProductDAO productDAO;

    @Autowired
    public ProductController(IProductDAO productDAO) {
        this.productDAO = productDAO;
    }

    @RequestMapping(path = "/products", method = RequestMethod.GET)
    public List<Product> getAllProducts() {
        return productDAO.getAllProducts();
    }

    @RequestMapping(path = "/products/{productID}", method = RequestMethod.GET)
    public Product getProductByID(@PathVariable int productID) {
        return productDAO.getProductById(productID);
    }
}
