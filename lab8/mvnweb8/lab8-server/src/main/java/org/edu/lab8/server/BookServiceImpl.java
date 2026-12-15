package org.edu.lab8.server;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.edu.lab8.shared.BookService;
import com.google.gwt.user.server.rpc.jakarta.RemoteServiceServlet;

/**
 * Серверная реализация сервиса библиотеки. Данные хранятся в памяти сервера.
 */
public class BookServiceImpl extends RemoteServiceServlet implements BookService {

    private static final long serialVersionUID = 1L;
    private static final Map<String, List<String>> LIBRARY_DATA = new LinkedHashMap<>();

    static {
        LIBRARY_DATA.put("Иванов И.И.", Arrays.asList(
                "М.А. Булгаков — «Мастер и Маргарита»",
                "Ф.М. Достоевский — «Преступление и наказание»"
        ));
        LIBRARY_DATA.put("Петров П.П.", Arrays.asList(
                "А. и Б. Стругацкие — «Пикник на обочине»",
                "С. Лем — «Солярис»"
        ));
        LIBRARY_DATA.put("Сидоров С.С.", Arrays.asList(
                "Дж. Оруэлл — «1984»",
                "Р. Брэдбери — «451 градус по Фаренгейту»"
        ));
    }

    /**
     * Возвращает список всех читателей из хранилища.
     *
     * @return список ФИО читателей
     */
    @Override
    public List<String> getReaders() {
        return new ArrayList<>(LIBRARY_DATA.keySet());
    }

    /**
     * Возвращает список книг, закреплённых за конкретным читателем.
     *
     * @param reader ФИО читателя
     * @return список книг читателя
     */
    @Override
    public List<String> getBooksByReader(String reader) {
        return LIBRARY_DATA.getOrDefault(reader, Collections.emptyList());
    }
}