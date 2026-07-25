<!DOCTYPE html>
<html>
    <head>
        <title>Login</title>
        <link rel="stylesheet" href="css/style.css">
    </head>

    <body>

        <h1>Animal Adoption Login</h1>

        <p style="color:red;">
            ${message}
        </p>

        <form action="LoginServlet" method="post">

            <label>Username:</label>
            <input type="text" name="username">
            <br><br>

            <label>Password:</label>
            <input type="password" name="password">
            <br><br>

            <button type="submit">
                Login
            </button>

        </form>

    </body>
</html>