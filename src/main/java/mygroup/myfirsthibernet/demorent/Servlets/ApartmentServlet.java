package mygroup.myfirsthibernet.demorent.Servlets;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mygroup.myfirsthibernet.demorent.ModelsDao.*;
import mygroup.myfirsthibernet.demorent.Models.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/apartments")
public class ApartmentServlet extends HttpServlet
{

    private ApartmentDAO apartmentDAO;
    private LandlordDAO landlordDAO;

    @Override
    public void init() {
        apartmentDAO = new ApartmentDAO();
        landlordDAO = new LandlordDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "list";

        switch (action)
        {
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
            throws ServletException, IOException
    {
        String action = request.getParameter("action");

        if ("insert".equals(action))
        {
            insert(request, response);
        }
        else if ("update".equals(action))
        {
            update(request, response);
        }
    }

    private void list(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException
    {
        request.setAttribute("apartments", apartmentDAO.getAll());
        forward(request, response, "apartment-list.jsp");
    }

    private void showForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException
    {
        request.setAttribute("landlords", landlordDAO.getAll());
        forward(request, response, "apartment-form.jsp");
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException
    {
        Long id = Long.parseLong(request.getParameter("id"));
        request.setAttribute("apartment", apartmentDAO.getById(id));
        request.setAttribute("landlords", landlordDAO.getAll());
        forward(request, response, "apartment-form.jsp");
    }

    private void insert(HttpServletRequest request, HttpServletResponse response)
            throws IOException
    {
        Apartment apartment = buildFromRequest(request);
        apartmentDAO.save(apartment);
        response.sendRedirect("apartments");
    }

    private void update(HttpServletRequest request, HttpServletResponse response)
            throws IOException
    {
        Long id = Long.parseLong(request.getParameter("id"));
        Apartment apartment = buildFromRequest(request);
        apartment.setId(id);
        apartmentDAO.update(apartment);
        response.sendRedirect("apartments");
    }

    private void delete(HttpServletRequest request, HttpServletResponse response)
            throws IOException
    {
        Long id = Long.parseLong(request.getParameter("id"));
        apartmentDAO.delete(id);
        response.sendRedirect("apartments");
    }

    private Apartment buildFromRequest(HttpServletRequest request)
    {
        String address = request.getParameter("address");
        String district = request.getParameter("district");
        int rooms = Integer.parseInt(request.getParameter("rooms"));
        double price = Double.parseDouble(request.getParameter("price"));
        Long landlordId = Long.parseLong(request.getParameter("landlordId"));
        Landlord landlord = landlordDAO.getById(landlordId);
        return new Apartment(address, district, rooms, price, landlord);
    }

    private void forward(HttpServletRequest req, HttpServletResponse res, String page)
            throws ServletException, IOException
    {
        req.getRequestDispatcher(page).forward(req, res);
    }
}