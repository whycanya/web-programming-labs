package edu.etu.web5;

import java.util.ArrayList;
import java.util.List;

/**
 * Вспомогательный класс для хранения и фильтрации списка книг.
 * Используется в JSP-страницах лабораторной работы № 5.
 *
 * @author Студент
 * @version 1.0
 */
public class BookHelper {

    /**
     * Возвращает список книг по фамилии автора.
     *
     * @param author фамилия автора
     * @return список строк с информацией о книгах
     * @throws IllegalArgumentException если фамилия автора не задана или книги не найдены
     */
    public static List<String[]> getBooksByAuthor(String author) {
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Фамилия автора не может быть пустой!");
        }

        List<String[]> allBooks = new ArrayList<>();
        allBooks.add(new String[]{"Булгаков", "Мастер и Маргарита", "Да"});
        allBooks.add(new String[]{"Булгаков", "Собачье сердце", "Да"});
        allBooks.add(new String[]{"Пелевин", "Чапаев и Пустота", "Нет"});
        allBooks.add(new String[]{"Достоевский", "Преступление и наказание", "Да"});

        List<String[]> result = new ArrayList<>();
        String query = author.trim();

        for (String[] book : allBooks) {
            if (book[0].equalsIgnoreCase(query) || "Все".equalsIgnoreCase(query)) {
                result.add(book);
            }
        }

        if (result.isEmpty()) {
            throw new IllegalArgumentException("Книги автора «" + query + "» не найдены в каталоге.");
        }

        return result;
    }
}