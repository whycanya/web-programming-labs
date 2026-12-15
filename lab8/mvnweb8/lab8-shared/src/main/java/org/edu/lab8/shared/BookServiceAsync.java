package org.edu.lab8.shared;

import java.util.List;
import com.google.gwt.user.client.rpc.AsyncCallback;

/**
 * Асинхронный интерфейс GWT RPC для клиентских вызовов сервиса библиотеки.
 */
public interface BookServiceAsync {

    /**
     * Асинхронно запрашивает список читателей с сервера.
     *
     * @param callback обработчик результата запроса
     */
    void getReaders(AsyncCallback<List<String>> callback);

    /**
     * Асинхронно запрашивает список книг для выбранного читателя.
     *
     * @param reader ФИО читателя
     * @param callback обработчик результата запроса
     */
    void getBooksByReader(String reader, AsyncCallback<List<String>> callback);
}