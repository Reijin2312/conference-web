package org.raijin.conference.service;

import org.raijin.conference.dto.EventResponse;
import org.raijin.conference.dto.ParticipantResponse;
import org.raijin.conference.dto.ParticipantSearchRow;
import org.raijin.conference.dto.RegistrationRequest;
import org.raijin.conference.dto.RegistrationResponse;
import org.raijin.conference.entity.ParticipantRole;

import java.util.List;

public interface RegistrationService {

    RegistrationResponse create(RegistrationRequest req);
    RegistrationResponse update(String eventId, String participantId, RegistrationRequest req);
    void delete(String eventId, String participantId);

    List<RegistrationResponse> listAll();
    List<RegistrationResponse> listByEvent(String eventId);
    List<RegistrationResponse> listByParticipant(String participantId);

    List<ParticipantResponse> listParticipantsByEvent(String eventId);
    List<EventResponse> listEventsByParticipant(String participantId);

    List<ParticipantSearchRow> searchJoin(String keyword, String eventNameLike, String locationLike, ParticipantRole role);
}
