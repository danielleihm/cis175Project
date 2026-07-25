package servlet;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/AdoptionServlet")
public class AdoptionServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String pet = request.getParameter("pet");

        String message;

        // Validation
        if (name == null || name.isEmpty()
                || email == null || email.isEmpty()
                || phone == null || phone.isEmpty()
                || pet == null || pet.isEmpty()) {

            message = "Please complete all required fields.";

        } else if (!email.contains("@")) {

            message = "Please enter a valid email address.";

        } else {

            message = "Thank you, " + name 
                    + "! Your adoption application has been submitted.";

        }

        request.setAttribute("message", message);

        request.getRequestDispatcher("applicationResult.jsp")
                .forward(request, response);
    }
}