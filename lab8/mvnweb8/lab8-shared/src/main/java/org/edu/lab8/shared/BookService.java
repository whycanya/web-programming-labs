package org.edu.lab8.shared;

import java.util.List;
import com.google.gwt.user.client.rpc.RemoteService;
import com.google.gwt.user.client.rpc.RemoteServiceRelativePath;

/**
 * Синхронный интерфейс GWT RPC для получения списка читателей и выданных им книг.
 */
@RemoteServiceRelativePath("books")
public interface BookService extends RemoteService {

    /**
     * Возвращает список всех зарегистрированных читателей библиотеки.
     *
     * @return список ФИО читателей
     */
    List<String> getReaders();

    /**
     * Возвращает список книг, выданных указанному читателю.
     *
     * @param reader ФИО выбранного читателя
     * @return список названий и авторов книг
     */
    List<String> getBooksByReader(String reader);
}