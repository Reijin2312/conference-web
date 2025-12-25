package org.raijin.conference.web.view;

import java.time.LocalDate;

public record EventForecastView(
        boolean available,
        String reasonKey,
        LocalDate startDate,
        LocalDate endDate,
        int points,
        int usedParticipants,
        double slope,
        double intercept,
        LocalDate targetDate,
        int predictedTotal
) {}
