package org.joelson.orienteering.winsplits.dto;

public record ClassDTO(
        String urlPart,
        int databaseId,
        int categoryId,
        String name,
        int runners,
        int controls) {
}
