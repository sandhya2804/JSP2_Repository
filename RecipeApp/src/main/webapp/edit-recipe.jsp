<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="model.Recipe" %>

<%
    Recipe recipe = (Recipe) request.getAttribute("recipe");
%>

<html>
<head>
    <title>Edit Recipe</title>

    <!-- Google Fonts -->
    <link href="https://fonts.googleapis.com/css2?family=Roboto:wght@400;700&family=Playfair+Display:wght@700&display=swap" rel="stylesheet">

    <style>
        body {
            font-family: 'Roboto', sans-serif;
            background: #f8f9fa;
            padding: 40px;
            color: #333;
        }

        h2 {
            font-family: 'Playfair Display', serif;
            font-size: 2.5em;
            color: #2c3e50;
            text-align: center;
            margin-bottom: 30px;
            animation: fadeInDown 1s ease;
        }

        form {
            background: #fff;
            padding: 30px;
            max-width: 600px;
            margin: 0 auto;
            border-radius: 10px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.1);
            animation: fadeIn 1s ease;
        }

        label {
            display: block;
            font-weight: bold;
            margin-top: 15px;
            margin-bottom: 5px;
        }

        input[type="text"], input[type="number"], textarea, select {
            width: 100%;
            padding: 10px;
            border: 1px solid #ccc;
            border-radius: 5px;
            font-size: 1em;
            transition: 0.3s;
        }

        input[type="text"]:focus, input[type="number"]:focus, textarea:focus, select:focus {
            border-color: #3498db;
            outline: none;
        }

        input[type="submit"] {
            margin-top: 20px;
            background-color: #27ae60;
            color: white;
            border: none;
            padding: 12px 25px;
            font-size: 1em;
            border-radius: 5px;
            cursor: pointer;
            transition: 0.3s;
        }

        input[type="submit"]:hover {
            background-color: #1e8449;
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

        .cooktime-container {
            display: flex;
            gap: 10px;
            align-items: center;
        }

        .cooktime-container input[type="number"] {
            flex: 1;
        }

        .cooktime-container select {
            flex: 0 0 100px;
        }
    </style>
</head>
<body>

<h2>Edit Recipe</h2>

<form action="<%= request.getContextPath() %>/recipe/update" method="post">

    <input type="hidden" name="id" value="<%= recipe.getId() %>">

    <label for="name">Name:</label>
    <input type="text" name="name" id="name"
           value="<%= recipe.getName() %>" required>

    <label for="ingredients">Ingredients:</label>
    <textarea name="ingredients" id="ingredients" rows="5" required><%= recipe.getIngredients() %></textarea>

    <label for="steps">Steps:</label>
    <textarea name="steps" id="steps" rows="5" required><%= recipe.getSteps() %></textarea>

    <label for="cooktime">Cook Time:</label>
    <input type="text" name="cooktime" id="cooktime"
           value="<%= recipe.getCooktime() %>" required>

    <input type="submit" value="Update Recipe">

</form>

</body>
</html>
