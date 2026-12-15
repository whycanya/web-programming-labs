<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isErrorPage="true"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Ошибка обработки запроса</title>
</head>
<body>
    <h2 style="color: red;">Произошла ошибка!</h2>
    <p><b>Причина:</b> <%= exception != null ? exception.getMessage() : "Неизвестная ошибка" %></p>
    <br>
    <a href="index.jsp">Вернуться на главную</a>
</body>
</html>