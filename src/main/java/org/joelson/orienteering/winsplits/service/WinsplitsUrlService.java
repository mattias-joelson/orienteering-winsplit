package org.joelson.orienteering.winsplits.service;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
class WinsplitsUrlService {

    @Value("${winsplits.default.url}")
    private String defaultUrl;

    @Getter
    @Value("${winsplits.events.url}")
    private String eventsUrl;

    @Value("${winsplits.classes.url}")
    private String classesUrl;

    @Value("${winsplits.table.url}")
    private String tableUrl;

    public String getDefaultEventsUrl() {
        return defaultUrl;
    }

    public String getDefaultClassesUrl(int databaseId) {
        return String.format("%s?page=classes&databaseId=%d", defaultUrl, databaseId);
    }

    public String getClassesUrl(int databaseId) {
        return String.format("%s?databaseId=%d", classesUrl, databaseId);
    }

    public String getDefaultTableUrl(int databaseId, int categoryId) {
        return String.format("%s?page=table&databaseId=%d&categoryId=%d", defaultUrl, databaseId, categoryId);
    }

    public String getTableUrl(int databaseId, int categoryId) {
        return String.format("%s?databaseId=%d&categoryId=%d", tableUrl, databaseId, categoryId);
    }

}
