package NIC;

import java.io.IOException;
import java.net.URLEncoder;
import java.util.Date;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/DataProcessor")
public class DataProcessor extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Устанавливаем кодировку UTF-8 для корректного чтения русских символов
        request.setCharacterEncoding("UTF-8");

        String username = request.getParameter("username");
        String bgcolor = request.getParameter("bgcolor");

        if (username == null || username.trim().isEmpty()) {
            username = "Гость";
        }
        if (bgcolor == null || bgcolor.trim().isEmpty()) {
            bgcolor = "white";
        }

        // Создаём Cookie с именем (кодируем в UTF-8) и цветом фона
        Cookie nameCookie = new Cookie("user.name", URLEncoder.encode(username.trim(), "UTF-8"));
        Cookie colorCookie = new Cookie("user.color", bgcolor);

        // Время жизни Cookie — 24 часа (в секундах)
        nameCookie.setMaxAge(24 * 60 * 60);
        colorCookie.setMaxAge(24 * 60 * 60);

        response.addCookie(nameCookie);
        response.addCookie(colorCookie);

        // Работа с сессией: подсчёт обращений и фиксация времени визита
        HttpSession session = request.getSession();
        Integer visitCount = (Integer) session.getAttribute("visitCount");
        if (visitCount == null) {
            visitCount = 1;
        } else {
            visitCount++;
        }

        session.setAttribute("visitCount", visitCount);
        session.setAttribute("lastVisit", new Date());

        // Перенаправление на страницу отображения результатов
        response.sendRedirect("result.jsp");
    }
}