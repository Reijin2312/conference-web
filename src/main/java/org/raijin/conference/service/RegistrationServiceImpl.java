package org.raijin.conference.service;

import org.raijin.conference.dto.EventResponse;
import org.raijin.conference.dto.ParticipantResponse;
import org.raijin.conference.dto.ParticipantSearchRow;
import org.raijin.conference.dto.RegistrationRequest;
import org.raijin.conference.dto.RegistrationResponse;
import org.raijin.conference.entity.Event;
import org.raijin.conference.entity.Participant;
import org.raijin.conference.entity.ParticipantRole;
import org.raijin.conference.entity.Registration;
import org.raijin.conference.entity.RegistrationId;
import org.raijin.conference.error.NotFoundException;
import org.raijin.conference.repository.EventRepository;
import org.raijin.conference.repository.ParticipantRepository;
import org.raijin.conference.repository.RegistrationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class RegistrationServiceImpl implements RegistrationService {

    private final RegistrationRepository registrations;
    private final EventRepository events;
    private final ParticipantRepository participants;

    public RegistrationServiceImpl(RegistrationRepository registrations, EventRepository events, ParticipantRepository participants) {
        this.registrations = registrations;
        this.events = events;
        this.participants = participants;
    }

    @Override
    public RegistrationResponse create(RegistrationRequest req) {
        Event event = events.findById(req.getEventId())
                .orElseThrow(() -> new NotFoundException("Event not found: " + req.getEventId()));
        Participant participant = participants.findById(req.getParticipantId())
                .orElseThrow(() -> new NotFoundException("Participant not found: " + req.getParticipantId()));

        RegistrationId id = new RegistrationId(req.getEventId(), req.getParticipantId());
        if (registrations.existsById(id)) {
            throw new IllegalStateException("Registration already exists for event=" + req.getEventId() + ", participant=" + req.getParticipantId());
        }

        Registration r = new Registration();
        r.setId(id);
        r.setEvent(event);
        r.setParticipant(participant);
        r.setRegistrationDate(req.getRegistrationDate());
        r.setRole(req.getRole());
        r.setTicketType(req.getTicketType());
        r.setInterests(req.getInterests());
        r.setTopic(req.getTopic());
        r.setPresentationDurationMin(req.getPresentationDurationMin());
        r.setOrganization(req.getOrganization());
        r.setAssignedTasks(req.getAssignedTasks());
        r.setShiftTime(req.getShiftTime());

        return toResponse(registrations.save(r));
    }

    @Override
    public RegistrationResponse update(String eventId, String participantId, RegistrationRequest req) {
        RegistrationId id = new RegistrationId(eventId, participantId);
        Registration r = registrations.findById(id)
                .orElseThrow(() -> new NotFoundException("Registration not found: event=" + eventId + ", participant=" + participantId));

        r.setRegistrationDate(req.getRegistrationDate());
        r.setRole(req.getRole());
        r.setTicketType(req.getTicketType());
        r.setInterests(req.getInterests());
        r.setTopic(req.getTopic());
        r.setPresentationDurationMin(req.getPresentationDurationMin());
        r.setOrganization(req.getOrganization());
        r.setAssignedTasks(req.getAssignedTasks());
        r.setShiftTime(req.getShiftTime());

        return toResponse(registrations.save(r));
    }

    @Override
    public void delete(String eventId, String participantId) {
        RegistrationId id = new RegistrationId(eventId, participantId);
        if (!registrations.existsById(id)) {
            throw new NotFoundException("Registration not found: event=" + eventId + ", participant=" + participantId);
        }
        registrations.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RegistrationResponse> listAll() {
        return registrations.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<RegistrationResponse> listByEvent(String eventId) {
        if (!events.existsById(eventId)) throw new NotFoundException("Event not found: " + eventId);
        return registrations.findByEvent_EventIdOrderByRegistrationDateAscId_ParticipantIdAsc(eventId).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<RegistrationResponse> listByParticipant(String participantId) {
        if (!participants.existsById(participantId)) throw new NotFoundException("Participant not found: " + participantId);
        return registrations.findByParticipant_ParticipantIdOrderByRegistrationDateAscId_EventIdAsc(participantId).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ParticipantResponse> listParticipantsByEvent(String eventId) {
        if (!events.existsById(eventId)) throw new NotFoundException("Event not found: " + eventId);
        return registrations.findByEvent_EventIdOrderByRegistrationDateAscId_ParticipantIdAsc(eventId).stream()
                .map(Registration::getParticipant)
                .distinct()
                .map(this::toParticipantResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<EventResponse> listEventsByParticipant(String participantId) {
        if (!participants.existsById(participantId)) throw new NotFoundException("Participant not found: " + participantId);
        return registrations.findByParticipant_ParticipantIdOrderByRegistrationDateAscId_EventIdAsc(participantId).stream()
                .map(Registration::getEvent)
                .distinct()
                .map(this::toEventResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ParticipantSearchRow> searchJoin(String keyword, String eventNameLike, String locationLike, ParticipantRole role) {
        return registrations.searchJoin(keyword, eventNameLike, locationLike, role);
    }

    private RegistrationResponse toResponse(Registration r) {
        return new RegistrationResponse(
                r.getEvent().getEventId(),
                r.getEvent().getName(),
                r.getEvent().getEventDate(),
                r.getEvent().getLocation(),
                r.getParticipant().getParticipantId(),
                r.getParticipant().getFullName(),
                r.getParticipant().getEmail(),
                r.getRegistrationDate(),
                r.getRole(),
                r.getTicketType(),
                r.getInterests(),
                r.getTopic(),
                r.getPresentationDurationMin(),
                r.getOrganization(),
                r.getAssignedTasks(),
                r.getShiftTime()
        );
    }

    private ParticipantResponse toParticipantResponse(Participant p) {
        return new ParticipantResponse(
                p.getParticipantId(),
                p.getEventId(),
                p.getFullName(),
                p.getEmail(),
                p.getRegistrationDate(),
                p.getRole(),
                p.getTicketType(),
                p.getInterests(),
                p.getTopic(),
                p.getPresentationDurationMin(),
                p.getOrganization(),
                p.getAssignedTasks(),
                p.getShiftTime()
        );
    }

    private EventResponse toEventResponse(Event e) {
        return new EventResponse(e.getEventId(), e.getName(), e.getEventDate(), e.getLocation());
    }
}
