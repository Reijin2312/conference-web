package org.raijin.conference.controller;

import org.raijin.conference.dto.ParticipantSearchRow;
import org.raijin.conference.dto.RegistrationRequest;
import org.raijin.conference.dto.RegistrationResponse;
import org.raijin.conference.entity.ParticipantRole;
import org.raijin.conference.service.RegistrationService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/registrations")
public class RegistrationController {

    private final RegistrationService registrations;

    public RegistrationController(RegistrationService registrations) {
        this.registrations = registrations;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RegistrationResponse create(@Valid @RequestBody RegistrationRequest req) {
        return registrations.create(req);
    }

    @GetMapping
    public List<RegistrationResponse> listAll() {
        return registrations.listAll();
    }

    @GetMapping("/event/{eventId}")
    public List<RegistrationResponse> listByEvent(@PathVariable("eventId") String eventId) {
        return registrations.listByEvent(eventId);
    }

    @GetMapping("/participant/{participantId}")
    public List<RegistrationResponse> listByParticipant(@PathVariable("participantId") String participantId) {
        return registrations.listByParticipant(participantId);
    }

    @PutMapping("/{eventId}/{participantId}")
    public RegistrationResponse update(
            @PathVariable("eventId") String eventId,
            @PathVariable("participantId") String participantId,
            @Valid @RequestBody RegistrationRequest req
    ) {
        return registrations.update(eventId, participantId, req);
    }

    @DeleteMapping("/{eventId}/{participantId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("eventId") String eventId, @PathVariable("participantId") String participantId) {
        registrations.delete(eventId, participantId);
    }

    @GetMapping("/search")
    public List<ParticipantSearchRow> searchJoin(
            @RequestParam(name = "keyword", required = false) String keyword,
            @RequestParam(name = "eventName", required = false) String eventName,
            @RequestParam(name = "location", required = false) String location,
            @RequestParam(name = "role", required = false) ParticipantRole role
    ) {
        return registrations.searchJoin(keyword, eventName, location, role);
    }
}
