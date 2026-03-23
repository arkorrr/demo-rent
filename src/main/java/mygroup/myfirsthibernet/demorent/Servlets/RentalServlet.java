package mygroup.myfirsthibernet.demorent.Servlets;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mygroup.myfirsthibernet.demorent.ModelsDao.*;
import mygroup.myfirsthibernet.demorent.Models.*;
import java.io.IOException;
import java.time.LocalDate;


@WebServlet("/rentals")
public class RentalServlet extends HttpServlet {

    private RentalDAO rentalDAO;
    private ClientDAO clientDAO;
    private ApartmentDAO apartmentDAO;

    @Override
    public void init() {
        rentalDAO = new RentalDAO();
        clientDAO = new ClientDAO();
        apartmentDAO = new ApartmentDAO();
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
        request.setAttribute("rentals", rentalDAO.getAll());
        request.setAttribute("avgPrice", rentalDAO.getAvgPrice());
        request.setAttribute("maxPrice", rentalDAO.getMaxPrice());
        request.setAttribute("minPrice", rentalDAO.getMinPrice());
        forward(request, response, "rental-list.jsp");
    }

    private void showForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("clients", clientDAO.getAll());
        request.setAttribute("apartments", apartmentDAO.getAll());
        forward(request, response, "rental-form.jsp");
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Long id = Long.parseLong(request.getParameter("id"));
        request.setAttribute("rental", rentalDAO.getById(id));
        request.setAttribute("clients", clientDAO.getAll());
        request.setAttribute("apartments", apartmentDAO.getAll());
        forward(request, response, "rental-form.jsp");
    }

    private void insert(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        Rental rental = buildFromRequest(request);
        rentalDAO.save(rental);
        response.sendRedirect("rentals");
    }

    private void update(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        Long id = Long.parseLong(request.getParameter("id"));
        Rental rental = buildFromRequest(request);
        rental.setId(id);
        rentalDAO.update(rental);
        response.sendRedirect("rentals");
    }

    private void delete(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        Long id = Long.parseLong(request.getParameter("id"));
        rentalDAO.delete(id);
        response.sendRedirect("rentals");
    }

    //об'єкт Rental з параметрів форми
    private Rental buildFromRequest(HttpServletRequest request) {
        LocalDate startDate = LocalDate.parse(request.getParameter("startDate"));
        LocalDate endDate = LocalDate.parse(request.getParameter("endDate"));
        Long clientId = Long.parseLong(request.getParameter("clientId"));
        Long apartmentId = Long.parseLong(request.getParameter("apartmentId"));
        Client client = clientDAO.getById(clientId);
        Apartment apartment = apartmentDAO.getById(apartmentId);
        return new Rental(startDate, endDate, client, apartment);
    }

    private void forward(HttpServletRequest req, HttpServletResponse res, String page)
            throws ServletException, IOException {
        req.getRequestDispatcher(page).forward(req, res);
    }
}