package org.raijin.conference.controller;

import org.raijin.conference.dto.ParticipantRequest;
import org.raijin.conference.dto.ParticipantResponse;
import org.raijin.conference.dto.ParticipantSearchRow;
import org.raijin.conference.entity.ParticipantRole;
import org.raijin.conference.service.ParticipantService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api")
public class ParticipantController {

    private final ParticipantService participants;

    public ParticipantController(ParticipantService participants) {
        this.participants = participants;
    }

    @PostMapping("/participants")
    @ResponseStatus(HttpStatus.CREATED)
    public ParticipantResponse create(@Valid @RequestBody ParticipantRequest req) {
        return participants.create(req);
    }

    @GetMapping("/participants")
    public List<ParticipantResponse> list() {
        return participants.list();
    }

    @GetMapping("/participants/{participantId}")
    public ParticipantResponse get(@PathVariable("participantId") String participantId) {
        return participants.get(participantId);
    }

    @PutMapping("/participants/{participantId}")
    public ParticipantResponse update(@PathVariable("participantId") String participantId, @Valid @RequestBody ParticipantRequest req) {
        return participants.update(participantId, req);
    }

    @DeleteMapping("/participants/{participantId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("participantId") String participantId) {
        participants.delete(participantId);
    }

    @GetMapping("/events/{eventId}/participants")
    public List<ParticipantResponse> listByEvent(@PathVariable("eventId") String eventId) {
        return participants.listByEvent(eventId);
    }

    @GetMapping("/search/participants")
    public List<ParticipantSearchRow> searchJoin(
            @RequestParam(name = "keyword", required = false) String keyword,
            @RequestParam(name = "eventName", required = false) String eventName,
            @RequestParam(name = "location", required = false) String location,
            @RequestParam(name = "role", required = false) ParticipantRole role
    ) {
        return participants.searchJoin(keyword, eventName, location, role);
    }
}
