package controller;

import dao.RecipeDAO;
import model.Recipe;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/recipe/*")
public class RecipeServlet extends HttpServlet {

    private RecipeDAO recipeDAO;

    public void init() {
        recipeDAO = new RecipeDAO();
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        doGet(req, res);
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String action = req.getPathInfo(); // /new, /insert, /edit, /delete, /update, /list
        if (action == null) action = "/list";

        switch (action) {
            case "/new": showNewForm(req, res); break;
            case "/insert": insertRecipe(req, res); break;
            case "/delete": deleteRecipe(req, res); break;
            case "/edit": showEditForm(req, res); break;
            case "/update": updateRecipe(req, res); break;
            default: listRecipes(req, res);
        }
    }

    private void listRecipes(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        List<Recipe> list = recipeDAO.selectAllRecipes();
        req.setAttribute("listRecipes", list);
        RequestDispatcher rd = req.getRequestDispatcher("/list-recipes.jsp");
        rd.forward(req, res);
    }

    private void showNewForm(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        RequestDispatcher rd = req.getRequestDispatcher("/add-recipe.jsp");
        rd.forward(req, res);
    }

    private void showEditForm(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        Recipe recipe = recipeDAO.selectRecipe(id);
        req.setAttribute("recipe", recipe);
        RequestDispatcher rd = req.getRequestDispatcher("/edit-recipe.jsp");
        rd.forward(req, res);
    }

    private void insertRecipe(HttpServletRequest req, HttpServletResponse res)
            throws IOException {
        Recipe recipe = new Recipe(
                0,
                req.getParameter("name"),
                req.getParameter("ingredients"),
                req.getParameter("steps"),
                req.getParameter("cooktime")
        );
        recipeDAO.insertRecipe(recipe);
        res.sendRedirect(req.getContextPath() + "/recipe/list");
    }

    private void updateRecipe(HttpServletRequest req, HttpServletResponse res)
            throws IOException {
        Recipe recipe = new Recipe(
                Integer.parseInt(req.getParameter("id")),
                req.getParameter("name"),
                req.getParameter("ingredients"),
                req.getParameter("steps"),
                req.getParameter("cooktime")
        );
        recipeDAO.updateRecipe(recipe);
        res.sendRedirect(req.getContextPath() + "/recipe/list");
    }

    private void deleteRecipe(HttpServletRequest req, HttpServletResponse res)
            throws IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        recipeDAO.deleteRecipe(id);
        res.sendRedirect(req.getContextPath() + "/recipe/list");
    }
}
