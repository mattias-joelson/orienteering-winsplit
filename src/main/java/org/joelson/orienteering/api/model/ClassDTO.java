package org.joelson.orienteering.api.model;

public record ClassDTO(
        String urlPart,
        String name,
        int runners,
        int controls) {
}
