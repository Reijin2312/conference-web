package org.raijin.conference.dto;

import java.time.LocalDate;

public record EventResponse(
        String eventId,
        String name,
        LocalDate eventDate,
        String location
) {}
