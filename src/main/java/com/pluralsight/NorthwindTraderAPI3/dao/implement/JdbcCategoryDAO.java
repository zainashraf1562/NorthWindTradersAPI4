package com.pluralsight.NorthwindTraderAPI3.dao.implement;

import com.pluralsight.NorthwindTraderAPI3.dao.interfaces.ICategoryDAO;
import com.pluralsight.NorthwindTraderAPI3.model.Category;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Component
public class JdbcCategoryDAO implements ICategoryDAO {
    private DataSource dataSource;

    public JdbcCategoryDAO(DataSource dataSource) {
        this.dataSource = dataSource;

    }

    @Override
    public List<Category> getAllCategories() {
        List<Category> categories = new ArrayList<>();
        String getAllQuery = "SELECT * FROM categories";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement selectStatement = connection.prepareStatement(getAllQuery);
             ResultSet resultSet = selectStatement.executeQuery()) {
            while (resultSet.next()) {

                int categoryID = resultSet.getInt("CategoryID");
                String CategoryName = resultSet.getString("CategoryName");

                categories.add(new Category(categoryID, CategoryName));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return categories;
    }

    @Override
    public Category getCategoryById(int CategoryID) {
        Category category = null;
        String getByIdQuery = "SELECT * FROM categories WHERE CategoryID = ?";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement selectStatement = connection.prepareStatement(getByIdQuery)) {
            selectStatement.setInt(1, CategoryID);
            try (ResultSet resultSet = selectStatement.executeQuery()) {
                if (resultSet.next()) {

                    int categoryIDFromDB = resultSet.getInt("CategoryID");
                    String categoryName = resultSet.getString("CategoryName");

                    category = new Category(categoryIDFromDB, categoryName);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return category;
    }

}
