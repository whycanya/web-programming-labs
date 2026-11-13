package lab.web;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/BooksList")
public class BooksList extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public BooksList() {
        super();
    }

    /**
     * Основной метод для обработки как GET, так и POST запросов.
     * Считывает параметры, параметры инициализации и формирует HTML-ответ.
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. Чтение параметра инициализации (задается в web.xml)
        String initParam = getInitParameter("siteMode");

        // 2. Задание кодировки для корректного чтения параметров запроса на русском языке
        request.setCharacterEncoding("utf-8");

        // 3. Чтение динамического параметра "name" из строки запроса
        String name = request.getParameter("name");

        // 4. Установка типа содержимого и кодировки для ответа клиенту
        response.setContentType("text/html;charset=UTF-8");

        // 5. Получение потока вывода для записи HTML-страницы
        PrintWriter out = response.getWriter();
        try {
            out.println("<html>");
            out.println("<head><title>Список книг</title></head>");
            out.println("<body>");
            
            // Вывод информации с учетом параметров
            out.println("<h1>Список книг читателя " + (name != null ? name : "без имени") + "</h1>");
            if (initParam != null) {
                out.println("<p>Режим работы: " + initParam + "</p>");
            }

            // Вывод таблицы с данными
            out.println("<table border='1'>");
            out.println("<tr><td><b>Автор книги</b></td><td><b>Название книги</b></td><td><b>Прочитал</b></td></tr>");
            out.println("<tr><td>Булгаков</td><td>Мастер и Маргарита</td><td>Да</td></tr>");
            out.println("<tr><td>Пелевин</td><td>Чапаев и Пустота</td><td>Нет</td></tr>");
            out.println("</table>");
            
            out.println("</body>");
            out.println("</html>");
        } finally {
            // Закрытие потока вывода
            out.close();
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}