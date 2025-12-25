package org.raijin.conference.web;

import org.raijin.conference.entity.ParticipantRole;
import org.raijin.conference.entity.TicketType;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.Map;

@ControllerAdvice(basePackages = "org.raijin.conference.web")
public class ViewModelAttributes {

    private static final Map<String, String> ROLE_LABELS = Map.of(
            ParticipantRole.ATTENDEE.name(), "Слушатель",
            ParticipantRole.SPEAKER.name(), "Докладчик",
            ParticipantRole.VOLUNTEER.name(), "Волонтер"
    );

    private static final Map<String, String> TICKET_LABELS = Map.of(
            TicketType.REGULAR.name(), "Стандартный",
            TicketType.VIP.name(), "Премиальный",
            TicketType.STUDENT.name(), "Студенческий"
    );

    @ModelAttribute("roleLabels")
    public Map<String, String> roleLabels() {
        return ROLE_LABELS;
    }

    @ModelAttribute("ticketLabels")
    public Map<String, String> ticketLabels() {
        return TICKET_LABELS;
    }
}
