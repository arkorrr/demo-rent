<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="mygroup.myfirsthibernet.demorent.Models.*" %>
<!DOCTYPE html>
<html>
<head><title>Клиент</title></head>
<body>

<%
    Client client = (Client) request.getAttribute("client");
    boolean isEdit = client != null;
%>

<h2><%= isEdit ? "Редактировать клиента" : "Добавить клиента" %></h2>

<form method="post" action="clients">
    <input type="hidden" name="action" value="<%= isEdit ? "update" : "insert" %>">
    <% if (isEdit) { %>
    <input type="hidden" name="id" value="<%= client.getId() %>">
    <% } %>
    <table>
        <tr>
            <td>ФИО:</td>
            <td><input type="text" name="fullName" required
                       value="<%= isEdit ? client.getFullName() : "" %>"></td>
        </tr>
        <tr>
            <td>Телефон:</td>
            <td><input type="text" name="phone"
                       value="<%= isEdit ? client.getPhone() : "" %>"></td>
        </tr>
        <tr>
            <td>Желаемое кол-во комнат:</td>
            <td><input type="number" name="desiredRooms" min="1"
                       value="<%= isEdit ? client.getDesiredRooms() : "1" %>"></td>
        </tr>
        <tr>
            <td>Желаемый район:</td>
            <td><input type="text" name="desiredDistrict"
                       value="<%= isEdit ? client.getDesiredDistrict() : "" %>"></td>
        </tr>
        <tr>
            <td>Желаемая цена (до):</td>
            <td><input type="number" name="desiredPrice" step="0.01" min="0"
                       value="<%= isEdit ? client.getDesiredPrice() : "0" %>"></td>
        </tr>
        <tr>
            <td></td>
            <td>
                <input type="submit" value="<%= isEdit ? "Сохранить" : "Добавить" %>">
                &nbsp;<a href="clients">Отменить</a>
            </td>
        </tr>
    </table>
</form>

</body>
</html>
