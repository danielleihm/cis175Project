<%@ page isELIgnored="false" %>
<!DOCTYPE html>
<html>
    <head>
        <title>Animal Adoption</title>
        <link rel="stylesheet" href="css/style.css">
    </head>

    <body>

        <h1>Animal Adoption System</h1>

        <%
            if (session.getAttribute("username") != null) {
        %>

        <p>
            Welcome, ${sessionScope.username}!
        </p>

        <%
            }
        %>

        <a href="PetServlet">
            View Available Pets
        </a>

        <br><br>

        <a href="adoptionForm.jsp">
            Apply for Adoption
        </a>

        <br><br>

        <a href="login.jsp">
            Login
        </a>

        <br><br>

        <a href="LogoutServlet">
            Logout
        </a>

    </body>
</html>