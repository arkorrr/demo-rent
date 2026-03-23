<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="mygroup.myfirsthibernet.demorent.Models.*" %>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html>
<head><title>Квартира</title></head>
<body>

<%
    Apartment apartment = (Apartment) request.getAttribute("apartment");
    List<Landlord> landlords = (List<Landlord>) request.getAttribute("landlords");
    boolean isEdit = apartment != null;
%>

<h2><%= isEdit ? "Редактировать квартиру" : "Добавить квартиру" %></h2>

<form method="post" action="apartments">
    <input type="hidden" name="action" value="<%= isEdit ? "update" : "insert" %>">
    <% if (isEdit) { %>
    <input type="hidden" name="id" value="<%= apartment.getId() %>">
    <% } %>
    <table>
        <tr>
            <td>Адрес:</td>
            <td><input type="text" name="address" required
                       value="<%= isEdit ? apartment.getAddress() : "" %>"></td>
        </tr>
        <tr>
            <td>Район:</td>
            <td><input type="text" name="district"
                       value="<%= isEdit ? apartment.getDistrict() : "" %>"></td>
        </tr>
        <tr>
            <td>Количество комнат:</td>
            <td><input type="number" name="rooms" min="1"
                       value="<%= isEdit ? apartment.getRooms() : "1" %>"></td>
        </tr>
        <tr>
            <td>Цена/месяц:</td>
            <td><input type="number" name="price" step="0.01" min="0"
                       value="<%= isEdit ? apartment.getPrice() : "0" %>"></td>
        </tr>
        <tr>
            <td>Арендодатель:</td>
            <td>
                <select name="landlordId">
                    <% if (landlords != null) {
                        for (Landlord l : landlords) {
                            boolean selected = isEdit && apartment.getLandlord() != null
                                    && apartment.getLandlord().getId().equals(l.getId());
                    %>
                    <option value="<%= l.getId() %>" <%= selected ? "selected" : "" %>>
                        <%= l.getFullName() %>
                    </option>
                    <% } } %>
                </select>
            </td>
        </tr>
        <tr>
            <td></td>
            <td>
                <input type="submit" value="<%= isEdit ? "Сохранить" : "Добавить" %>">
                &nbsp;<a href="apartments">Отменить</a>
            </td>
        </tr>
    </table>
</form>

</body>
</html>
