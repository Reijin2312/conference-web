package org.raijin.conference.service;

import org.raijin.conference.dto.EventRequest;
import org.raijin.conference.dto.EventResponse;
import org.raijin.conference.entity.Event;
import org.raijin.conference.error.NotFoundException;
import org.raijin.conference.repository.EventRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class EventServiceImpl implements EventService {

    private final EventRepository events;

    public EventServiceImpl(EventRepository events) {
        this.events = events;
    }

    @Override
    public EventResponse create(EventRequest req) {
        Event e = new Event(req.getEventId(), req.getName(), req.getEventDate(), req.getLocation());
        Event saved = events.save(e);
        return toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EventResponse> list() {
        return events.findAll().stream()
                .map(EventServiceImpl::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public EventResponse get(String eventId) {
        return toResponse(events.findById(eventId)
                .orElseThrow(() -> new NotFoundException("Event not found: " + eventId)));
    }

    @Override
    public EventResponse update(String eventId, EventRequest req) {
        Event e = events.findById(eventId)
                .orElseThrow(() -> new NotFoundException("Event not found: " + eventId));

        e.setName(req.getName());
        e.setEventDate(req.getEventDate());
        e.setLocation(req.getLocation());

        return toResponse(events.save(e));
    }

    @Override
    public void delete(String eventId) {
        if (!events.existsById(eventId)) throw new NotFoundException("Event not found: " + eventId);
        events.deleteById(eventId);
    }

    private static EventResponse toResponse(Event e) {
        return new EventResponse(e.getEventId(), e.getName(), e.getEventDate(), e.getLocation());
    }
}
