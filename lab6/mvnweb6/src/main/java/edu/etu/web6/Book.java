package edu.etu.web6;

/**
 * Модель книги для отображения через JSTL и пользовательские теги.
 *
 * @author Куликов А.П.
 * @version 1.0
 */
public class Book {
    private String author;
    private String title;
    private boolean read;

    /**
     * Конструктор объекта книги.
     *
     * @param author фамилия и инициалы автора
     * @param title название книги
     * @param read статус прочтения (true — прочитана, false — нет)
     */
    public Book(String author, String title, boolean read) {
        this.author = author;
        this.title = title;
        this.read = read;
    }

    /**
     * Возвращает автора книги.
     *
     * @return автор книги
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Возвращает название книги.
     *
     * @return название книги
     */
    public String getTitle() {
        return title;
    }

    /**
     * Проверяет, прочитана ли книга.
     *
     * @return true, если книга прочитана
     */
    public boolean isRead() {
        return read;
    }
}