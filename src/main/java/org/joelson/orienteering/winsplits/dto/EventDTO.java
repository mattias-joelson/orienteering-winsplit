package org.joelson.orienteering.winsplits.dto;

import java.time.LocalDate;

public record EventDTO(
        LocalDate date,
        String urlPart,
        int databaseId,
        String name,
        String organizer,
        int classes) {
}
