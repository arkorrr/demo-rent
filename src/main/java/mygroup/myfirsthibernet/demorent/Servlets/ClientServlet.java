package mygroup.myfirsthibernet.demorent.Servlets;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mygroup.myfirsthibernet.demorent.ModelsDao.*;
import mygroup.myfirsthibernet.demorent.Models.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/clients")
public class ClientServlet extends HttpServlet {

    private ClientDAO clientDAO;

    @Override
    public void init() {
        clientDAO = new ClientDAO();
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
            case "search":
                search(request, response);
                break;
            case "rentedLastMonth":
                filterList(clientDAO.rentedWithinLastMonth(), "Арендовали в течение месяца", request, response);
                break;
            case "expiringMonth":
                filterList(clientDAO.expiringWithinMonth(), "Срок аренды истекает в течение месяца", request, response);
                break;
            case "avgLessMonth":
                filterList(clientDAO.avgRentalLessThanMonth(), "Средний срок < месяца", request, response);
                break;
            case "avgMoreYear":
                filterList(clientDAO.avgRentalMoreThanYear(), "Средний срок > года", request, response);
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

        if ("insert".equals(action)) {
            insert(request, response);
        } else if ("update".equals(action)) {
            update(request, response);
        }
    }

    private void list(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException
    {
        request.setAttribute("clients", clientDAO.getAll());
        request.setAttribute("title", "Всі клієнти");
        forward(request, response, "client-list.jsp");
    }

    private void showForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException
    {
        forward(request, response, "client-form.jsp");
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException
    {
        Long id = Long.parseLong(request.getParameter("id"));
        request.setAttribute("client", clientDAO.getById(id));
        forward(request, response, "client-form.jsp");
    }

    private void insert(HttpServletRequest request, HttpServletResponse response)
            throws IOException
    {
        Client client = buildClientFromRequest(request);
        clientDAO.save(client);
        response.sendRedirect("clients");
    }

    private void update(HttpServletRequest request, HttpServletResponse response)
            throws IOException
    {
        Long id = Long.parseLong(request.getParameter("id"));
        Client client = buildClientFromRequest(request);
        client.setId(id);
        clientDAO.update(client);
        response.sendRedirect("clients");
    }

    private void delete(HttpServletRequest request, HttpServletResponse response)
            throws IOException
    {
        Long id = Long.parseLong(request.getParameter("id"));
        clientDAO.delete(id);
        response.sendRedirect("clients");
    }


    private void search(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException
    {
        List<Client> clients = clientDAO.search(
                request.getParameter("fullName"),
                request.getParameter("phone"),
                request.getParameter("rooms"),
                request.getParameter("district"),
                request.getParameter("price")
        );
        request.setAttribute("clients", clients);
        request.setAttribute("title", "Результати пошуку");
        forward(request, response, "client-list.jsp");
    }


    private void filterList(List<Client> clients, String title,
                            HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException
    {
        request.setAttribute("clients", clients);
        request.setAttribute("title", title);
        forward(request, response, "client-list.jsp");
    }

    private Client buildClientFromRequest(HttpServletRequest request)
    {
        String fullName = request.getParameter("fullName");
        String phone = request.getParameter("phone");
        int rooms = Integer.parseInt(request.getParameter("desiredRooms"));
        String district = request.getParameter("desiredDistrict");
        double price = Double.parseDouble(request.getParameter("desiredPrice"));
        return new Client(fullName, phone, rooms, district, price);
    }

    private void forward(HttpServletRequest req, HttpServletResponse res, String page)
            throws ServletException, IOException
    {
        RequestDispatcher dispatcher = req.getRequestDispatcher(page);
        dispatcher.forward(req, res);
    }
}