<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="mygroup.myfirsthibernet.demorent.Models.*" %>
<!DOCTYPE html>
<html>
<head><title>Арендодатель</title></head>
<body>

<%
    Landlord landlord = (Landlord) request.getAttribute("landlord");
    boolean isEdit = landlord != null;
%>

<h2><%= isEdit ? "Редактировать арендодателя" : "Добавить арендодателя" %></h2>

<form method="post" action="landlords">
    <input type="hidden" name="action" value="<%= isEdit ? "update" : "insert" %>">
    <% if (isEdit) { %>
    <input type="hidden" name="id" value="<%= landlord.getId() %>">
    <% } %>
    <table>
        <tr>
            <td>ФИО:</td>
            <td><input type="text" name="fullName" required
                       value="<%= isEdit ? landlord.getFullName() : "" %>"></td>
        </tr>
        <tr>
            <td>Телефон:</td>
            <td><input type="text" name="phone"
                       value="<%= isEdit ? landlord.getPhone() : "" %>"></td>
        </tr>
        <tr>
            <td></td>
            <td>
                <input type="submit" value="<%= isEdit ? "Сохранить" : "Добавить" %>">
                &nbsp;<a href="landlords">Отменить</a>
            </td>
        </tr>
    </table>
</form>

</body>
</html>
