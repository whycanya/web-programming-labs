package org.edu.lab8.client;

import java.util.List;
import org.edu.lab8.shared.BookService;
import org.edu.lab8.shared.BookServiceAsync;
import com.google.gwt.core.client.EntryPoint;
import com.google.gwt.core.client.GWT;
import com.google.gwt.user.client.rpc.AsyncCallback;
import com.google.gwt.user.client.ui.Button;
import com.google.gwt.user.client.ui.HTML;
import com.google.gwt.user.client.ui.HorizontalPanel;
import com.google.gwt.user.client.ui.Label;
import com.google.gwt.user.client.ui.ListBox;
import com.google.gwt.user.client.ui.RootPanel;
import com.google.gwt.user.client.ui.VerticalPanel;

/**
 * Точка входа GWT-приложения «Книги читателей»: выбор читателя и показ списка его книг.
 */
public class BookModule implements EntryPoint {

    private final BookServiceAsync bookService = GWT.create(BookService.class);

    /**
     * Строит пользовательский интерфейс и загружает список читателей с сервера.
     */
    @Override
    public void onModuleLoad() {
        VerticalPanel mainPanel = new VerticalPanel();
        mainPanel.setSpacing(8);

        HTML title = new HTML("<h1>Книги читателей</h1>");
        Label promptLabel = new Label("Выберите читателя:");

        ListBox readerListBox = new ListBox();
        Button fetchButton = new Button("Получить список книг");
        HTML resultArea = new HTML();

        HorizontalPanel controlsPanel = new HorizontalPanel();
        controlsPanel.setSpacing(6);
        controlsPanel.add(readerListBox);
        controlsPanel.add(fetchButton);

        mainPanel.add(title);
        mainPanel.add(promptLabel);
        mainPanel.add(controlsPanel);
        mainPanel.add(resultArea);

        RootPanel.get("appContainer").add(mainPanel);

        // Загрузка списка читателей при открытии страницы
        bookService.getReaders(new AsyncCallback<List<String>>() {
            @Override
            public void onFailure(Throwable caught) {
                resultArea.setHTML("<p style='color:red;'>Ошибка загрузки читателей: " + caught.getMessage() + "</p>");
            }

            @Override
            public void onSuccess(List<String> readers) {
                readerListBox.clear();
                for (String reader : readers) {
                    readerListBox.addItem(reader);
                }
            }
        });

        // Обработка нажатия кнопки получения списка книг
        fetchButton.addClickHandler(event -> {
            int selectedIndex = readerListBox.getSelectedIndex();
            if (selectedIndex < 0) {
                return;
            }
            String selectedReader = readerListBox.getItemText(selectedIndex);
            bookService.getBooksByReader(selectedReader, new AsyncCallback<List<String>>() {
                @Override
                public void onFailure(Throwable caught) {
                    resultArea.setHTML("<p style='color:red;'>Ошибка получения книг: " + caught.getMessage() + "</p>");
                }

                @Override
                public void onSuccess(List<String> books) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("<h3>Книги читателя ").append(selectedReader).append(":</h3><ul>");
                    for (String book : books) {
                        sb.append("<li>").append(book).append("</li>");
                    }
                    sb.append("</ul>");
                    resultArea.setHTML(sb.toString());
                }
            });
        });
    }
}