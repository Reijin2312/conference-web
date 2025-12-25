package org.raijin.conference.dto;

import org.raijin.conference.entity.ParticipantRole;
import org.raijin.conference.entity.TicketType;

import java.time.LocalDate;
import java.util.List;

public record ParticipantResponse(
        String participantId,
        String eventId,

        String fullName,
        String email,
        LocalDate registrationDate,
        ParticipantRole role,

        TicketType ticketType,
        List<String> interests,

        String topic,
        Integer presentationDurationMin,
        String organization,

        List<String> assignedTasks,
        String shiftTime
) {}
