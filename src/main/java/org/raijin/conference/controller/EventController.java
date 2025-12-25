package org.raijin.conference.controller;

import org.raijin.conference.dto.EventRequest;
import org.raijin.conference.dto.EventResponse;
import org.raijin.conference.service.EventService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/events")
public class EventController {

    private final EventService events;

    public EventController(EventService events) {
        this.events = events;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EventResponse create(@Valid @RequestBody EventRequest req) {
        return events.create(req);
    }

    @GetMapping
    public List<EventResponse> list() {
        return events.list();
    }

    @GetMapping("/{eventId}")
    public EventResponse get(@PathVariable("eventId") String eventId) {
        return events.get(eventId);
    }

    @PutMapping("/{eventId}")
    public EventResponse update(@PathVariable("eventId") String eventId, @Valid @RequestBody EventRequest req) {
        return events.update(eventId, req);
    }

    @DeleteMapping("/{eventId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("eventId") String eventId) {
        events.delete(eventId);
    }
}
