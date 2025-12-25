package org.raijin.conference.dto;

import org.raijin.conference.entity.ParticipantRole;

import java.time.LocalDate;

public record ParticipantSearchRow(
        String participantId,
        String fullName,
        ParticipantRole role,
        String email,
        LocalDate registrationDate,

        String eventId,
        String eventName,
        LocalDate eventDate,
        String location
) {}
