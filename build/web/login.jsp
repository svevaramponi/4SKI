<%-- 
    Document   : login
    Created on : 7 mar 2026, 09:06:10
    Author     : sveva
--%>

<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login Utente</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f2f2f2;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
        }
        .box {
            background-color: white;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0px 0px 10px rgba(0,0,0,0.2);
            width: 300px;
        }
        .menu-item {
            margin-bottom: 15px;
        }
        .menu-item label {
            display: block;
            margin-bottom: 5px;
            font-weight: bold;
        }
        .menu-item input {
            width: 100%;
            padding: 8px;
            box-sizing: border-box;
        }
        button {
            width: 100%;
            padding: 10px;
            background-color: #0077cc;
            color: white;
            border: none;
            border-radius: 5px;
            cursor: pointer;
            font-size: 16px;
        }
        button:hover {
            background-color: #005fa3;
        }
        .error {
            color: red;
            margin-bottom: 10px;
            text-align: center;
        }
    </style>
</head>
<body>

    <div class="box">
        <h2 style="text-align:center;">Login</h2>

        <!-- Messaggio di errore -->
        <% if (request.getAttribute("errore") != null) { %>
            <div class="error"><%= request.getAttribute("errore") %></div>
        <% } %>

        <form action="DatiUtente" method="POST">
            <div class="menu-item">
                <label for="cliente">Nome Utente:</label>
                <input type="text" id="cliente" name="utente" placeholder="Inserisci nome" required>
            </div>

            <div class="menu-item">
                <label for="password">Password:</label>
                <input type="password" id="password" name="password" placeholder="Inserisci password" required>
            </div>

            <button type="submit">Login</button>
        </form>
    </div>

</body>
</html>
