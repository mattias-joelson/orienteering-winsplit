package org.joelson.orienteering.winsplit.dto;

import java.time.LocalDate;

public record EventDTO(
        LocalDate date,
        String urlPart,
        String name,
        String organizer,
        int classes) {
}
