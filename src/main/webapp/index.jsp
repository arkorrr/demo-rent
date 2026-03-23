<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Система аренды квартир</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 30px;
        }

        table {
            border-collapse: collapse;
        }

        td {
            padding: 8px 15px;
            border: 1px solid #999;
        }
    </style>
</head>
<body>

<h2>Система аренды квартир</h2>
<hr>

<table>
    <tr>
        <td><a href="clients">Клиенты</a></td>
        <td>Просмотр, добавление, редактирование, удаление, поиск</td>
    </tr>
    <tr>
        <td><a href="landlords">Арендодатели</a></td>
        <td>Просмотр, добавление, редактирование, удаление</td>
    </tr>
    <tr>
        <td><a href="apartments">Квартиры</a></td>
        <td>Просмотр, добавление, редактирование, удаление</td>
    </tr>
    <tr>
        <td><a href="rentals">Аренды</a></td>
        <td>Просмотр, добавление, редактирование, удаление, статистика</td>
    </tr>
</table>

</body>
</html>
