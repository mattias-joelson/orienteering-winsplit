package org.joelson.orienteering.winsplits.dto;

import java.time.Duration;

public record LegResultDTO(Duration legDuration, Duration bomDuration, boolean estimatedLeg, Duration totalDuration,
        boolean estimatedTotal) {
}
