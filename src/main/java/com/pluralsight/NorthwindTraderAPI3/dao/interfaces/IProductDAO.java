package com.pluralsight.NorthwindTraderAPI3.dao.interfaces;

import com.pluralsight.NorthwindTraderAPI3.model.Product;

import java.util.List;

public interface IProductDAO {
    List<Product> getAllProducts();


    Product getProductById(int productId);

}
