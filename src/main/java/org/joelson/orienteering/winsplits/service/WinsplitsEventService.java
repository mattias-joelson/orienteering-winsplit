package org.joelson.orienteering.winsplits.service;

import org.joelson.orienteering.common.exception.ElementNotFoundException;
import org.joelson.orienteering.common.util.DateUtil;
import org.joelson.orienteering.common.util.ParamUtil;
import org.joelson.orienteering.winsplits.dto.ClassDTO;
import org.joelson.orienteering.winsplits.dto.EventDTO;
import org.jsoup.Connection;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class WinsplitsEventService {

    @Value("${winsplits.default.url}")
    String defaultUrl;

    @Value("${winsplits.classes.url}")
    String classesUrl;

    private Element getTableBody(int databaseId) {
        Document document;
        try {
            Connection session = Jsoup.newSession();
            session.newRequest(String.format("%s?page=classes&databaseId=%d", defaultUrl, databaseId)).get();
            document = session.newRequest(String.format("%s?databaseId=%d", classesUrl, databaseId)).get();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        Element container = document.getElementsByClass("container").first();
        if (container == null || container.childrenSize() == 0) {
            throw new ElementNotFoundException("Winsplits databaseId=" + databaseId + " not found.", Map.of("databaseId", databaseId));
        }
        Element table = container.child(0);
        return table.child(0);
    }

    public EventDTO getEventData(int databaseId) {
        Element tableBody = getTableBody(databaseId);
        Element tableHeader = tableBody.child(0);
        Element tableHeaderCell = tableHeader.child(0);
        String eventDescription = tableHeaderCell.text();
        return getEventDataFromDescription(databaseId, eventDescription);
    }

    private static EventDTO getEventDataFromDescription(int databaseId, String eventDescription) {
        int bracketStart = eventDescription.lastIndexOf('[');
        int bracketEnd = eventDescription.lastIndexOf(']');
        int lastComma = eventDescription.lastIndexOf(',', bracketStart);
        LocalDate date = DateUtil.parseDate(eventDescription.substring(bracketStart + 1, bracketEnd));
        String organizer = eventDescription.substring(lastComma + 1, bracketStart).trim();
        String name = eventDescription.substring(0, lastComma).trim();

        return new EventDTO(date, null, databaseId, name, organizer, -1);
    }

    public List<ClassDTO> getEventClasses(int databaseId) {
        List<ClassDTO> classes = new ArrayList<>();
        Element tableBody = getTableBody(databaseId);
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
        int controls = controlsFromString(row.child(column + 2).text());
        return new ClassDTO(urlPart, databaseIdFromUrlPart(urlPart), categoryIdFromUrlPart(urlPart), name, runners,
                controls);
    }

    private static int databaseIdFromUrlPart(String urlPart) {
        return Integer.parseInt(ParamUtil.getParameter(urlPart, "databaseId"));
    }

    private static int categoryIdFromUrlPart(String urlPart) {
        return Integer.parseInt(ParamUtil.getParameter(urlPart, "categoryId"));
    }

    private static int controlsFromString(String s) {
        if (s.contains("-")) {
            return Integer.parseInt(s.substring(s.indexOf("-") + 1));
        }
        return Integer.parseInt(s);
    }
}
