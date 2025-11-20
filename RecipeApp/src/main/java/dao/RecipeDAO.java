package dao;

import java.sql.*;
import java.util.*;
import model.Recipe;

public class RecipeDAO {

    private String jdbcURL = "jdbc:mysql://localhost:3306/recipedb";
    private String jdbcUsername = "root";
    private String jdbcPassword = "sandhya";

    private static final String INSERT_RECIPE =
            "INSERT INTO recipes (name, ingredients, steps, cooktime) VALUES (?, ?, ?, ?)";
    private static final String SELECT_RECIPE_BY_ID =
            "SELECT * FROM recipes WHERE id=?";
    private static final String SELECT_ALL_RECIPES =
            "SELECT * FROM recipes";
    private static final String DELETE_RECIPE =
            "DELETE FROM recipes WHERE id=?";
    private static final String UPDATE_RECIPE =
            "UPDATE recipes SET name=?, ingredients=?, steps=?, cooktime=? WHERE id=?";

    protected Connection getConnection() throws SQLException {
        Connection conn = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
        } catch (Exception e) { e.printStackTrace(); }
        return conn;
    }

    public void insertRecipe(Recipe recipe) {
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT_RECIPE)) {

            ps.setString(1, recipe.getName());
            ps.setString(2, recipe.getIngredients());
            ps.setString(3, recipe.getSteps());
            ps.setString(4, recipe.getCooktime());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public Recipe selectRecipe(int id) {
        Recipe recipe = null;
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_RECIPE_BY_ID)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                recipe = new Recipe(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("ingredients"),
                        rs.getString("steps"),
                        rs.getString("cooktime")
                );
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return recipe;
    }

    public List<Recipe> selectAllRecipes() {
        List<Recipe> recipes = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_ALL_RECIPES)) {

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                recipes.add(new Recipe(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("ingredients"),
                        rs.getString("steps"),
                        rs.getString("cooktime")
                ));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return recipes;
    }

    public boolean updateRecipe(Recipe recipe) {
        boolean updated = false;
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(UPDATE_RECIPE)) {

            ps.setString(1, recipe.getName());
            ps.setString(2, recipe.getIngredients());
            ps.setString(3, recipe.getSteps());
            ps.setString(4, recipe.getCooktime());
            ps.setInt(5, recipe.getId());

            updated = ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return updated;
    }

    public boolean deleteRecipe(int id) {
        boolean deleted = false;
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(DELETE_RECIPE)) {

            ps.setInt(1, id);
            deleted = ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return deleted;
    }
}
