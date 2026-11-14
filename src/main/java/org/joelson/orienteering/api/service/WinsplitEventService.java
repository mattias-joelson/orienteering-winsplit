package org.joelson.orienteering.api.service;

import org.joelson.orienteering.api.model.ClassDTO;
import org.jsoup.Connection;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
public class WinsplitEventService {

    @Value("${winsplit.default.url}")
    String defaultUrl;

    @Value("${winsplit.classes.url}")
    String classesUrl;

    public List<ClassDTO> getEventClasses(int databaseId) {
        List<ClassDTO> classes = new ArrayList<>();
        Document document;
        try {
            Connection session = Jsoup.newSession();
            session.newRequest(String.format("%s?page=classes&databaseId=%d", defaultUrl, databaseId)).get();
            document = session.newRequest(String.format("%s?databaseId=%d", classesUrl, databaseId)).get();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        Element container = document.getElementsByClass("container").first();
        Element table = container.child(0);
        Element tableBody = table.child(0);
        for (int i = 2; i < tableBody.childrenSize() - 1; i += 1) {
            Element row = tableBody.child(i);
            int rowSize = (row.childrenSize() / 3) * 3;
            for (int column = 0; column < rowSize; column += 3) {
                classes.add(parseClass(row, column));
            }
        }
        return classes;
    }

    private static ClassDTO parseClass(Element row, int column) {
        Element link = row.child(column).child(0).child(0);
        String urlPart = link.attr("href");
        String name = link.text().trim();
        int runners = Integer.parseInt(row.child(column + 1).text());
        int controls = Integer.parseInt(row.child(column + 2).text());
        return new ClassDTO(urlPart, name, runners, controls);
    }
}
