package org.joelson.orienteering.winsplit.dto;

import java.time.Duration;

public record LegResultDTO(Duration legDuration, Duration bomDuration, Duration totalDuration) {
}
