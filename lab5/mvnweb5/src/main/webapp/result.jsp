<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" errorPage="error.jsp"%>
<%@ page import="java.util.List, edu.etu.web5.BookHelper"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Результаты поиска</title>
</head>
<body>
<%
    request.setCharacterEncoding("UTF-8");
    String reader = request.getParameter("reader");
    String author = request.getParameter("author");

    List<String[]> books = BookHelper.getBooksByAuthor(author);
%>
    <h2>Список книг читателя: <%= (reader != null && !reader.trim().isEmpty()) ? reader : "Гость" %></h2>
    <table border="1" cellpadding="5">
        <tr>
            <th>Автор книги</th>
            <th>Название книги</th>
            <th>Прочитал</th>
        </tr>
        <% for (String[] book : books) { %>
        <tr>
            <td><%= book[0] %></td>
            <td><%= book[1] %></td>
            <td><%= book[2] %></td>
        </tr>
        <% } %>
    </table>
    <br>
    <a href="index.jsp">Вернуться к форме поиска</a>
</body>
</html>