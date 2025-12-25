package org.raijin.conference.service;

import org.raijin.conference.dto.ParticipantRequest;
import org.raijin.conference.dto.ParticipantResponse;
import org.raijin.conference.dto.ParticipantSearchRow;
import org.raijin.conference.entity.Event;
import org.raijin.conference.entity.Participant;
import org.raijin.conference.entity.ParticipantRole;
import org.raijin.conference.error.NotFoundException;
import org.raijin.conference.repository.EventRepository;
import org.raijin.conference.repository.ParticipantRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ParticipantServiceImpl implements ParticipantService {

    private final ParticipantRepository participants;
    private final EventRepository events;

    public ParticipantServiceImpl(ParticipantRepository participants, EventRepository events) {
        this.participants = participants;
        this.events = events;
    }

    @Override
    public ParticipantResponse create(ParticipantRequest req) {
        Event event = events.findById(req.getEventId())
                .orElseThrow(() -> new NotFoundException("Event not found: " + req.getEventId()));

        Participant p = new Participant();
        p.setParticipantId(req.getParticipantId());
        p.setEventId(event.getEventId());
        p.setEvent(event);

        p.setFullName(req.getFullName());
        p.setEmail(req.getEmail());
        p.setRegistrationDate(req.getRegistrationDate());
        p.setRole(req.getRole());

        p.setTicketType(req.getTicketType());
        p.setInterests(req.getInterests());
        p.setTopic(req.getTopic());
        p.setPresentationDurationMin(req.getPresentationDurationMin());
        p.setOrganization(req.getOrganization());
        p.setAssignedTasks(req.getAssignedTasks());
        p.setShiftTime(req.getShiftTime());

        return toResponse(participants.save(p));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ParticipantResponse> list() {
        return participants.findAll().stream()
                .map(ParticipantServiceImpl::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public ParticipantResponse get(String participantId) {
        return toResponse(participants.findById(participantId)
                .orElseThrow(() -> new NotFoundException("Participant not found: " + participantId)));
    }

    @Override
    public ParticipantResponse update(String participantId, ParticipantRequest req) {
        Participant p = participants.findById(participantId)
                .orElseThrow(() -> new NotFoundException("Participant not found: " + participantId));

        if (!p.getEventId().equals(req.getEventId())) {
            Event event = events.findById(req.getEventId())
                    .orElseThrow(() -> new NotFoundException("Event not found: " + req.getEventId()));
            p.setEventId(event.getEventId());
            p.setEvent(event);
        }

        p.setFullName(req.getFullName());
        p.setEmail(req.getEmail());
        p.setRegistrationDate(req.getRegistrationDate());
        p.setRole(req.getRole());

        p.setTicketType(req.getTicketType());
        p.setInterests(req.getInterests());
        p.setTopic(req.getTopic());
        p.setPresentationDurationMin(req.getPresentationDurationMin());
        p.setOrganization(req.getOrganization());
        p.setAssignedTasks(req.getAssignedTasks());
        p.setShiftTime(req.getShiftTime());

        return toResponse(participants.save(p));
    }

    @Override
    public void delete(String participantId) {
        if (!participants.existsById(participantId)) throw new NotFoundException("Participant not found: " + participantId);
        participants.deleteById(participantId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ParticipantResponse> listByEvent(String eventId) {
        if (!events.existsById(eventId)) throw new NotFoundException("Event not found: " + eventId);
        return participants.findByEventIdOrderByRegistrationDateAscParticipantIdAsc(eventId).stream()
                .map(ParticipantServiceImpl::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ParticipantSearchRow> searchJoin(String keyword, String eventNameLike, String locationLike, ParticipantRole role) {
        return participants.searchJoin(keyword, eventNameLike, locationLike, role);
    }

    private static ParticipantResponse toResponse(Participant p) {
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
}
