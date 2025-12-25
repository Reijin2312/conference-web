package org.raijin.conference.service;

import org.raijin.conference.dto.ParticipantRequest;
import org.raijin.conference.dto.ParticipantResponse;
import org.raijin.conference.dto.ParticipantSearchRow;
import org.raijin.conference.entity.ParticipantRole;

import java.util.List;

public interface ParticipantService {
    ParticipantResponse create(ParticipantRequest req);
    List<ParticipantResponse> list();
    ParticipantResponse get(String participantId);
    ParticipantResponse update(String participantId, ParticipantRequest req);
    void delete(String participantId);

    List<ParticipantResponse> listByEvent(String eventId);
    List<ParticipantSearchRow> searchJoin(String keyword, String eventName, String location, ParticipantRole role);
}
