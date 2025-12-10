package com.pluralsight.NorthwindTraderAPI3.dao.implement;

import com.pluralsight.NorthwindTraderAPI3.dao.interfaces.IProductDAO;
import com.pluralsight.NorthwindTraderAPI3.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Component
public class JdbcProductDAO implements IProductDAO {

    private DataSource dataSource;

    @Autowired
    public JdbcProductDAO(DataSource dataSource) {
        this.dataSource = dataSource;
    }


    @Override
    public List<Product> getAllProducts() {
        List<Product> products = new ArrayList<>();
        String getAllQuery = "SELECT * FROM products";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement selectStatement = connection.prepareStatement(getAllQuery);
             ResultSet resultSet = selectStatement.executeQuery()) {
            while (resultSet.next()) {
                int productId = resultSet.getInt("productId");
                double unitPrice = resultSet.getDouble("unitPrice");
                String productName = resultSet.getString("productName");
                int categoryId = resultSet.getInt("categoryId");
                products.add(new Product(productId, productName,categoryId, unitPrice));
            }
        } catch (SQLException e) {
            e.printStackTrace(); // Log or handle the SQL exception.
        }
        return products;
    }

    @Override
    public Product getProductById(int productId) {
        Product product = null;
        String getByIdQuery = "SELECT * FROM products WHERE ProductID = ?";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement selectStatement = connection.prepareStatement(getByIdQuery)) {
            selectStatement.setInt(1, productId);

            try (ResultSet resultSet = selectStatement.executeQuery()) {
                if (resultSet.next()) {

                    int id = resultSet.getInt("ProductID");
                    String productName = resultSet.getString("ProductName");
                    int categoryId = resultSet.getInt("CategoryID");
                    double unitPrice = resultSet.getDouble("UnitPrice");

                    product = new Product(id, productName, categoryId, unitPrice);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return product;
    }

}
