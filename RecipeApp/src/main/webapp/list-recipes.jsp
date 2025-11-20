<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Recipe" %>
<html>
<head>
    <title>Recipe List</title>
    <!-- Google Fonts -->
    <link href="https://fonts.googleapis.com/css2?family=Roboto:wght@400;700&family=Playfair+Display:wght@700&display=swap" rel="stylesheet">
    <style>
        /* General page styling */
        body {
            font-family: 'Roboto', sans-serif;
            background: #f8f9fa;
            margin: 0;
            padding: 30px;
            color: #333;
        }

        h2 {
            font-family: 'Playfair Display', serif;
            font-size: 2.5em;
            margin-bottom: 20px;
            text-align: center;
            color: #2c3e50;
            animation: fadeInDown 1s ease;
        }

        a.add-recipe {
            display: inline-block;
            margin-bottom: 20px;
            padding: 10px 20px;
            background-color: #3498db;
            color: #fff;
            text-decoration: none;
            border-radius: 5px;
            transition: 0.3s;
        }

        a.add-recipe:hover {
            background-color: #2980b9;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            background: #fff;
            box-shadow: 0 4px 10px rgba(0,0,0,0.1);
            border-radius: 10px;
            overflow: hidden;
            animation: fadeIn 1s ease;
        }

        th, td {
            padding: 15px;
            text-align: left;
        }

        th {
            background-color: #2c3e50;
            color: #fff;
            font-size: 1.1em;
            text-transform: uppercase;
            letter-spacing: 1px;
            animation: fadeIn 1.5s ease;
        }

        tr:nth-child(even) {
            background-color: #f2f2f2;
        }

        tr:hover {
            background-color: #e0f7fa;
            transform: scale(1.02);
            transition: 0.3s;
        }

        a.action {
            color: #3498db;
            text-decoration: none;
            margin-right: 10px;
            font-weight: bold;
        }

        a.action:hover {
            text-decoration: underline;
        }

        /* Animations */
        @keyframes fadeInDown {
            from {opacity: 0; transform: translateY(-20px);}
            to {opacity: 1; transform: translateY(0);}
        }

        @keyframes fadeIn {
            from {opacity: 0;}
            to {opacity: 1;}
        }
    </style>
</head>
<body>

<h2>Recipe List</h2>

<!-- Link to add a new recipe -->
<a class="add-recipe" href="<%= request.getContextPath() %>/recipe/new">Add New Recipe</a>

<table>
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Ingredients</th>
        <th>Steps</th>
        <th>Cook Time</th>
        <th>Actions</th>
    </tr>

<%
    List<Recipe> list = (List<Recipe>) request.getAttribute("listRecipes");
    if (list != null && !list.isEmpty()) {
        for (Recipe r : list) {
%>
    <tr>
        <td><%= r.getId() %></td>
        <td><%= r.getName() %></td>
        <td><%= r.getIngredients() %></td>
        <td><%= r.getSteps() %></td>
        <td><%= r.getCooktime() %></td>
        <td>
            <a class="action" href="<%= request.getContextPath() %>/recipe/edit?id=<%= r.getId() %>">Edit</a> |
            <a class="action" href="<%= request.getContextPath() %>/recipe/delete?id=<%= r.getId() %>">Delete</a>
        </td>
    </tr>
<%
        }
    } else {
%>
    <tr>
        <td colspan="6" style="text-align:center; font-style: italic;">No recipes found.</td>
    </tr>
<%
    }
%>
</table>

</body>
</html>
