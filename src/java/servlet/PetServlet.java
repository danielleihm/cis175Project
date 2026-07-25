package servlet;

import java.io.IOException;
import java.util.ArrayList;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import model.Pet;
import database.PetDAO;

@WebServlet("/PetServlet")
public class PetServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("username") == null) {

            response.sendRedirect("login.jsp");
            return;

        }

        PetDAO dao = new PetDAO();

        ArrayList<Pet> pets = dao.getAllPets();

        request.setAttribute("pets", pets);

        request.getRequestDispatcher("pets.jsp").forward(request, response);
    }
}