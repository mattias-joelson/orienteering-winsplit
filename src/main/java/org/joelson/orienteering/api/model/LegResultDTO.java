package org.joelson.orienteering.api.model;

import java.time.Duration;

public record LegResultDTO(Duration legDuration, Duration bomDuration, Duration totalDuration) {
}
