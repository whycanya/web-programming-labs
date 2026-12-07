package lab.web;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.util.Locale;
import java.util.ResourceBundle;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Сервлет для отображения списка книг читателя с поддержкой интернационализации (ru / en).
 * Лабораторная работа № 4.
 */
@WebServlet("/BooksList")
public class BooksList extends HttpServlet {
    private static final long serialVersionUID = 1L;

    /**
     * Конструктор сервлета по умолчанию.
     */
    public BooksList() {
        super();
    }

    /**
     * Извлекает локализованную строку из ResourceBundle и при необходимости
     * перекодирует её из ISO-8859-1 в UTF-8.
     *
     * @param res объект ResourceBundle для выбранной локали
     * @param key ключ ресурса в файле .properties
     * @return строка в кодировке UTF-8
     * @throws UnsupportedEncodingException если кодировка не поддерживается
     */
    private String tr(ResourceBundle res, String key) throws UnsupportedEncodingException {
        String val = res.getString(key);
        // В Java 9+ файлы .properties читаются в UTF-8 по умолчанию;
        // если кириллица уже декодирована корректно, возвращаем строку без изменений
        if (val.chars().anyMatch(c -> c > 255)) {
            return val;
        }
        return new String(val.getBytes("ISO-8859-1"), "UTF-8");
    }

    /**
     * Основной метод обработки HTTP-запросов GET и POST.
     * Проверяет параметр lang, загружает соответствующий пакет ресурсов
     * и формирует локализованную HTML-страницу.
     *
     * @param request  объект запроса клиента
     * @param response объект ответа сервера
     * @throws ServletException при ошибке сервлета
     * @throws IOException      при ошибке ввода-вывода
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // 1. Установка кодировки для чтения параметров запроса
        request.setCharacterEncoding("UTF-8");

        // 2. Чтение и проверка параметра локализации lang
        String lang = request.getParameter("lang");
        if (lang == null) {
            response.sendError(HttpServletResponse.SC_NOT_ACCEPTABLE,
                    "Ожидался параметр lang");
            return;
        }
        if (!"en".equalsIgnoreCase(lang) && !"ru".equalsIgnoreCase(lang)) {
            response.sendError(HttpServletResponse.SC_NOT_ACCEPTABLE,
                    "Параметр lang может принимать значение en или ru");
            return;
        }

        // 3. Чтение параметра инициализации и динамического параметра name
        String initParam = getInitParameter("siteMode");
        String name = request.getParameter("name");

        // 4. Настройка типа содержимого и кодировки ответа
        response.setContentType("text/html;charset=UTF-8");

        // 5. Загрузка файла ресурсов (Messages.properties для ru, Messages_en.properties для en)
        Locale locale = "en".equalsIgnoreCase(lang) ? Locale.ENGLISH : Locale.ROOT;
        ResourceBundle res = ResourceBundle.getBundle("Messages", locale);

        // 6. Формирование HTML-страницы
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<title>" + tr(res, "page.title") + "</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>" + tr(res, "header.books") + " "
                    + (name != null ? name : tr(res, "no.name")) + "</h1>");

            if (initParam != null) {
                out.println("<p><b>" + tr(res, "site.mode") + ":</b> " + initParam + "</p>");
            }

            out.println("<table border='1'>");
            out.println("<tr>"
                    + "<td><b>" + tr(res, "col.author") + "</b></td>"
                    + "<td><b>" + tr(res, "col.title") + "</b></td>"
                    + "<td><b>" + tr(res, "col.read") + "</b></td>"
                    + "</tr>");
            out.println("<tr><td>Булгаков</td><td>Мастер и Маргарита</td><td>" + tr(res, "ans.yes") + "</td></tr>");
            out.println("<tr><td>Пелевин</td><td>Чапаев и Пустота</td><td>" + tr(res, "ans.no") + "</td></tr>");
            out.println("</table>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    /**
     * Обрабатывает HTTP GET-запросы.
     *
     * @param request  объект запроса клиента
     * @param response объект ответа сервера
     * @throws ServletException при ошибке сервлета
     * @throws IOException      при ошибке ввода-вывода
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Обрабатывает HTTP POST-запросы.
     *
     * @param request  объект запроса клиента
     * @param response объект ответа сервера
     * @throws ServletException при ошибке сервлета
     * @throws IOException      при ошибке ввода-вывода
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}