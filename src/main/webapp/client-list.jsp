<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="java.time.LocalDate" %>
<%@ page import="mygroup.myfirsthibernet.demorent.Models.*" %>
<!DOCTYPE html>
<html>
<head>
    <title>Клиенты</title>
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

<h2><%= request.getAttribute("title") %></h2>

<a href="clients?action=new">Добавить клиента</a> |
<a href="index.jsp">Главная</a>
<hr>

<%-- Поиск --%>
<h3>Поиск</h3>
<form method="get" action="clients">
    <input type="hidden" name="action" value="search">
    ФИО: <input type="text" name="fullName"
                value="<%= request.getParameter("fullName") != null ? request.getParameter("fullName") : "" %>">
    Телефон: <input type="text" name="phone"
                    value="<%= request.getParameter("phone") != null ? request.getParameter("phone") : "" %>">
    Комнат: <input type="number" name="rooms" size="4"
                   value="<%= request.getParameter("rooms") != null ? request.getParameter("rooms") : "" %>">
    Район: <input type="text" name="district"
                  value="<%= request.getParameter("district") != null ? request.getParameter("district") : "" %>">
    Цена до: <input type="number" name="price" size="8"
                    value="<%= request.getParameter("price") != null ? request.getParameter("price") : "" %>">
    <input type="submit" value="Найти">
    <a href="clients">Сбросить</a>
</form>

<%-- Фильтры задание 5 --%>
<h3>Фильтры</h3>
<a href="clients?action=rentedLastMonth">Арендовали в течение месяца</a> |
<a href="clients?action=expiringMonth">Заканчивается аренда</a> |
<a href="clients?action=avgLessMonth">Средний срок &lt; месяца</a> |
<a href="clients?action=avgMoreYear">Средний срок &gt; года</a>
<hr>

<%
    List<Client> clients = (List<Client>) request.getAttribute("clients");
    LocalDate today = LocalDate.now();
%>

<table>
    <tr>
        <th>ID</th>
        <th>ФИО</th>
        <th>Телефон</th>
        <th>Комнат</th>
        <th>Район</th>
        <th>Цена до</th>
        <th>Текущая аренда</th>  <%-- показываем активную аренду --%>
        <th>Действия</th>
    </tr>
    <% if (clients == null || clients.isEmpty()) { %>
    <tr><td colspan="8">Клиентов не найдено</td></tr>
    <% } else {
        for (Client c : clients) {
            Rental activeRental = null;
            if (c.getRentals() != null) {
                for (Rental r : c.getRentals()) {
                    if (r.getEndDate() != null && !r.getEndDate().isBefore(today)) {
                        activeRental = r;
                        break;
                    }
                }
            }
    %>
    <tr>
        <td><%= c.getId() %></td>
        <td><%= c.getFullName() %></td>
        <td><%= c.getPhone() %></td>
        <td><%= c.getDesiredRooms() %></td>
        <td><%= c.getDesiredDistrict() %></td>
        <td><%= c.getDesiredPrice() %></td>
        <td>
            <% if (activeRental != null) { %>
            <%= activeRental.getApartment() != null
                    ? activeRental.getApartment().getAddress() : "-" %>
            (до <%= activeRental.getEndDate() %>)
            <% } else { %>
            Нет активной аренды
            <% } %>
        </td>
        <td>
            <a href="clients?action=edit&id=<%= c.getId() %>">Изменить</a> |
            <a href="clients?action=delete&id=<%= c.getId() %>"
               onclick="return confirm('Удалить клиента?')">Удалить</a>
        </td>
    </tr>
    <% } } %>
</table>

</body>
</html>
