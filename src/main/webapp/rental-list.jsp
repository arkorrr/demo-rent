<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="java.time.LocalDate" %>
<%@ page import="mygroup.myfirsthibernet.demorent.Models.*" %>
<!DOCTYPE html>
<html>
<head>
    <title>Аренды</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 30px;
        }

        table {
            border-collapse: collapse;
            width: 100%;
        }

        th, td {
            border: 1px solid #999;
            padding: 6px 10px;
            text-align: left;
        }
    </style>
</head>
<body>

<h2>Аренды квартир</h2>

<a href="rentals?action=new">Добавить аренду</a> |
<a href="index.jsp">Главная</a>
<hr>

<table width="400">
    <tr>
        <td>Средняя цена аренды:</td>
        <td><%= request.getAttribute("avgPrice") %> грн/мес</td>
    </tr>
    <tr>
        <td>Максимальная цена:</td>
        <td><%= request.getAttribute("maxPrice") %> грн/мес</td>
    </tr>
    <tr>
        <td>Минимальная цена:</td>
        <td><%= request.getAttribute("minPrice") %> грн/мес</td>
    </tr>
</table>
<hr>

<%
    List<Rental> rentals = (List<Rental>) request.getAttribute("rentals");
    LocalDate today = LocalDate.now();
%>

<table>
    <tr>
        <th>ID</th>
        <th>Клиент</th>
        <th>Квартира</th>
        <th>Район</th>
        <th>Цена/мес</th>
        <th>Начало</th>
        <th>Конец</th>
        <th>Статус</th>
        <th>Действия</th>
    </tr>
    <% if (rentals == null || rentals.isEmpty()) { %>
    <tr><td colspan="9">Аренд не найдено</td></tr>
    <% } else {
        for (Rental r : rentals) {
            boolean isActive = r.getEndDate() != null && !r.getEndDate().isBefore(today);
    %>
    <tr>
        <td><%= r.getId() %></td>
        <td><%= r.getClient() != null ? r.getClient().getFullName() : "-" %></td>
        <td><%= r.getApartment() != null ? r.getApartment().getAddress() : "-" %></td>
        <td><%= r.getApartment() != null ? r.getApartment().getDistrict() : "-" %></td>
        <td><%= r.getApartment() != null ? r.getApartment().getPrice() : "-" %></td>
        <td><%= r.getStartDate() %></td>
        <td><%= r.getEndDate() %></td>
        <td><%= isActive ? "Активна" : "Завершена" %></td>
        <td>
            <a href="rentals?action=edit&id=<%= r.getId() %>">Изменить</a> |
            <a href="rentals?action=delete&id=<%= r.getId() %>"
               onclick="return confirm('Удалить аренду?')">Удалить</a>
        </td>
    </tr>
    <% } } %>
</table>

</body>
</html>
