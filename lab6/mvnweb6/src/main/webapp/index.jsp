<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Каталог книг — JSTL и Custom Tags (Лаб. 6)</title>
</head>
<body>
    <h2>Библиотека читателя (JSTL + Пользовательские теги)</h2>
    <form action="catalog.jsp" method="post">
        <label for="reader">ФИО читателя:</label><br>
        <input type="text" id="reader" name="reader" value="Куликов А.П." required><br><br>

        <label for="filter">Показать книги:</label><br>
        <select id="filter" name="filter">
            <option value="all">Все книги</option>
            <option value="read">Только прочитанные</option>
            <option value="unread">Только непрочитанные</option>
        </select><br><br>

        <input type="submit" value="Показать каталог">
    </form>
</body>
</html>