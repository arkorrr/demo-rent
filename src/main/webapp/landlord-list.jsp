<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="mygroup.myfirsthibernet.demorent.Models.*" %>
<!DOCTYPE html>
<html>
<head>
    <title>Арендодатели</title>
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

<h2>Арендодатели</h2>

<a href="landlords?action=new">Добавить арендодателя</a> |
<a href="index.jsp">Главная</a>
<hr>

<%
    List<Landlord> landlords = (List<Landlord>) request.getAttribute("landlords");
%>

<table>
    <tr>
        <th>ID</th>
        <th>ФИО</th>
        <th>Телефон</th>
        <th>Квартиры</th>
        <th>Действия</th>
    </tr>
    <% if (landlords == null || landlords.isEmpty()) { %>
    <tr><td colspan="5">Арендодателей не найдено</td></tr>
    <% } else {
        for (Landlord l : landlords) { %>
    <tr>
        <td><%= l.getId() %></td>
        <td><%= l.getFullName() %></td>
        <td><%= l.getPhone() %></td>
        <td>
            <% if (l.getApartments() != null) {
                for (Apartment a : l.getApartments()) { %>
            <%= a.getAddress() %> (<%=a.getRooms()%> комн.)<br>
            <% } } %>
        </td>
        <td>
            <a href="landlords?action=edit&id=<%= l.getId() %>">Изменить</a> |
            <a href="landlords?action=delete&id=<%= l.getId() %>"
               onclick="return confirm('Удалить арендодателя?')">Удалить</a>
        </td>
    </tr>
    <% } } %>
</table>

</body>
</html>
