package servlet;

import database.UserDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        UserDAO dao = new UserDAO();

        boolean validUser = dao.checkLogin(username, password);

        if (validUser) {

            HttpSession session = request.getSession();

            session.setAttribute("username", username);

            response.sendRedirect("index.jsp");

        } else {

            request.setAttribute("message",
                    "Invalid username or password.");

            request.getRequestDispatcher("login.jsp")
                    .forward(request, response);
        }
    }
}