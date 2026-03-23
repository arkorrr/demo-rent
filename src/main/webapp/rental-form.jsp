<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="mygroup.myfirsthibernet.demorent.Models.*" %>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html>
<head><title>Аренда</title></head>
<body>

<%
    Rental rental = (Rental) request.getAttribute("rental");
    List<Client> clients = (List<Client>) request.getAttribute("clients");
    List<Apartment> apartments = (List<Apartment>) request.getAttribute("apartments");
    boolean isEdit = rental != null;
%>

<h2><%= isEdit ? "Редактировать аренду" : "Добавить аренду" %></h2>

<form method="post" action="rentals">
    <input type="hidden" name="action" value="<%= isEdit ? "update" : "insert" %>">
    <% if (isEdit) { %>
    <input type="hidden" name="id" value="<%= rental.getId() %>">
    <% } %>
    <table>
        <tr>
            <td>Клиент:</td>
            <td>
                <select name="clientId">
                    <% if (clients != null) {
                        for (Client c : clients) {
                            boolean selected = isEdit && rental.getClient() != null
                                    && rental.getClient().getId().equals(c.getId());
                    %>
                    <option value="<%= c.getId() %>" <%= selected ? "selected" : "" %>>
                        <%= c.getFullName() %>
                    </option>
                    <% } } %>
                </select>
            </td>
        </tr>
        <tr>
            <td>Квартира:</td>
            <td>
                <select name="apartmentId">
                    <% if (apartments != null) {
                        for (Apartment a : apartments) {
                            boolean selected = isEdit && rental.getApartment() != null
                                    && rental.getApartment().getId().equals(a.getId());
                    %>
                    <option value="<%= a.getId() %>" <%= selected ? "selected" : "" %>>
                        <%= a.getAddress() %> (<%= a.getRooms() %> комн., <%= a.getPrice() %> грн)
                    </option>
                    <% } } %>
                </select>
            </td>
        </tr>
        <tr>
            <td>Дата начала:</td>
            <td><input type="date" name="startDate"
                       value="<%= isEdit ? rental.getStartDate() : "" %>"></td>
        </tr>
        <tr>
            <td>Дата окончания:</td>
            <td><input type="date" name="endDate"
                       value="<%= isEdit ? rental.getEndDate() : "" %>"></td>
        </tr>
        <tr>
            <td></td>
            <td>
                <input type="submit" value="<%= isEdit ? "Сохранить" : "Добавить" %>">
                &nbsp;<a href="rentals">Отменить</a>
            </td>
        </tr>
    </table>
</form>

</body>
</html>
