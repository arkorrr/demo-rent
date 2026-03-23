package mygroup.myfirsthibernet.demorent.Servlets;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mygroup.myfirsthibernet.demorent.ModelsDao.*;
import mygroup.myfirsthibernet.demorent.Models.*;

import java.io.IOException;

@WebServlet("/landlords")
public class LandlordServlet extends HttpServlet {

    private LandlordDAO landlordDAO;

    @Override
    public void init() {
        landlordDAO = new LandlordDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException
    {
        String action = request.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "new":
                showForm(request, response);
                break;
            case "edit":
                showEditForm(request, response);
                break;
            case "delete":
                delete(request, response);
                break;
            default:
                list(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("insert".equals(action)) {
            insert(request, response);
        } else if ("update".equals(action)) {
            update(request, response);
        }
    }

    private void list(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("landlords", landlordDAO.getAll());
        forward(request, response, "landlord-list.jsp");
    }

    private void showForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        forward(request, response, "landlord-form.jsp");
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Long id = Long.parseLong(request.getParameter("id"));
        request.setAttribute("landlord", landlordDAO.getById(id));
        forward(request, response, "landlord-form.jsp");
    }

    private void insert(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        Landlord landlord = new Landlord(
                request.getParameter("fullName"),
                request.getParameter("phone")
        );
        landlordDAO.save(landlord);
        response.sendRedirect("landlords");
    }

    private void update(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        Long id = Long.parseLong(request.getParameter("id"));
        Landlord landlord = new Landlord(
                request.getParameter("fullName"),
                request.getParameter("phone")
        );
        landlord.setId(id);
        landlordDAO.update(landlord);
        response.sendRedirect("landlords");
    }

    private void delete(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        Long id = Long.parseLong(request.getParameter("id"));
        landlordDAO.delete(id);
        response.sendRedirect("landlords");
    }

    private void forward(HttpServletRequest req, HttpServletResponse res, String page)
            throws ServletException, IOException {
        req.getRequestDispatcher(page).forward(req, res);
    }
}