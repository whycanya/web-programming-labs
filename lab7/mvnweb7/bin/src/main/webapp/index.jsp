<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Поиск книг (Лаб. 5)</title>
</head>
<body>
    <h2>Каталог книг читателя</h2>
    <p>Введите фамилию автора (например: <b>Булгаков</b>, <b>Пелевин</b>, <b>Достоевский</b> или <b>Все</b>):</p>
    
    <form action="result.jsp" method="post">
        <label for="reader">Имя читателя:</label><br>
        <input type="text" id="reader" name="reader" value="Иванов И.И." required><br><br>
        
        <label for="author">Автор книги:</label><br>
        <input type="text" id="author" name="author" placeholder="Оставьте пустым для теста ошибки"><br><br>
        
        <input type="submit" value="Найти книги">
    </form>
</body>
</html>