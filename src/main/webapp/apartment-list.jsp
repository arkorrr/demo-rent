<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="mygroup.myfirsthibernet.demorent.Models.*" %>
<!DOCTYPE html>
<html>
<head>
    <title>Квартиры</title>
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

<h2>Квартиры</h2>

<a href="apartments?action=new">Добавить квартиру</a> |
<a href="index.jsp">Главная</a>
<hr>

<%
    List<Apartment> apartments = (List<Apartment>) request.getAttribute("apartments");
%>

<table>
    <tr>
        <th>ID</th>
        <th>Адрес</th>
        <th>Район</th>
        <th>Комнат</th>
        <th>Цена/мес</th>
        <th>Арендодатель</th>
        <th>Действия</th>
    </tr>
    <% if (apartments == null || apartments.isEmpty()) { %>
    <tr><td colspan="7">Квартир не найдено</td></tr>
    <% } else {
        for (Apartment a : apartments) { %>
    <tr>
        <td><%= a.getId() %></td>
        <td><%= a.getAddress() %></td>
        <td><%= a.getDistrict() %></td>
        <td><%= a.getRooms() %></td>
        <td><%= a.getPrice() %></td>
        <td><%= a.getLandlord() != null ? a.getLandlord().getFullName() : "-" %></td>
        <td>
            <a href="apartments?action=edit&id=<%= a.getId() %>">Изменить</a> |
            <a href="apartments?action=delete&id=<%= a.getId() %>"
               onclick="return confirm('Удалить квартиру?')">Удалить</a>
        </td>
    </tr>
    <% } } %>
</table>

</body>
</html>
