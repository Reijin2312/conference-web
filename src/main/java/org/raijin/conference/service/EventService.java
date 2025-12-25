package org.raijin.conference.service;

import org.raijin.conference.dto.EventRequest;
import org.raijin.conference.dto.EventResponse;

import java.util.List;

public interface EventService {
    EventResponse create(EventRequest req);
    List<EventResponse> list();
    EventResponse get(String eventId);
    EventResponse update(String eventId, EventRequest req);
    void delete(String eventId);
}
