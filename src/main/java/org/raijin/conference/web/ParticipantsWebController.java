package org.raijin.conference.web;

import org.raijin.conference.dto.EventResponse;
import org.raijin.conference.dto.ParticipantRequest;
import org.raijin.conference.dto.ParticipantResponse;
import org.raijin.conference.entity.ParticipantRole;
import org.raijin.conference.entity.TicketType;
import org.raijin.conference.service.EventService;
import org.raijin.conference.service.ParticipantService;
import org.raijin.conference.web.form.ParticipantForm;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.*;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/participants")
public class ParticipantsWebController {

    private final ParticipantService participants;
    private final EventService events;

    public ParticipantsWebController(ParticipantService participants, EventService events) {
        this.participants = participants;
        this.events = events;
    }

    @GetMapping
    public String list(Model model) {
        List<EventResponse> eventList = events.list();
        Map<String, String> eventNames = eventList.stream()
                .collect(Collectors.toMap(EventResponse::eventId, e -> e.name() == null ? "" : e.name(), (a, b) -> a, LinkedHashMap::new));

        model.addAttribute("participants", participants.list());
        model.addAttribute("eventNames", eventNames);
        return "participants/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        ParticipantForm form = new ParticipantForm();
        form.setRole(ParticipantRole.ATTENDEE);

        model.addAttribute("participantForm", form);
        addDictionaries(model);
        model.addAttribute("mode", "create");
        return "participants/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("participantForm") ParticipantForm form, BindingResult binding, Model model) {
        if (binding.hasErrors()) {
            addDictionaries(model);
            model.addAttribute("mode", "create");
            return "participants/form";
        }
        participants.create(toRequest(form));
        return "redirect:/participants";
    }

    @GetMapping("/{participantId}/edit")
    public String editForm(@PathVariable("participantId") String participantId, Model model) {
        ParticipantResponse p = participants.get(participantId);
        ParticipantForm form = fromResponse(p);

        model.addAttribute("participantForm", form);
        addDictionaries(model);
        model.addAttribute("mode", "edit");
        return "participants/form";
    }

    @PostMapping("/{participantId}")
    public String update(@PathVariable("participantId") String participantId, @Valid @ModelAttribute("participantForm") ParticipantForm form, BindingResult binding, Model model) {
        if (binding.hasErrors()) {
            addDictionaries(model);
            model.addAttribute("mode", "edit");
            return "participants/form";
        }
        ParticipantRequest req = toRequest(form);
        req.setParticipantId(participantId);
        participants.update(participantId, req);
        return "redirect:/participants";
    }

    @PostMapping("/{participantId}/delete")
    public String delete(@PathVariable("participantId") String participantId) {
        participants.delete(participantId);
        return "redirect:/participants";
    }

    private void addDictionaries(Model model) {
        model.addAttribute("events", events.list());
        model.addAttribute("roles", ParticipantRole.values());
        model.addAttribute("ticketTypes", TicketType.values());
    }

    private static ParticipantRequest toRequest(ParticipantForm form) {
        ParticipantRequest req = new ParticipantRequest();
        req.setParticipantId(form.getParticipantId());
        req.setEventId(form.getEventId());
        req.setFullName(form.getFullName());
        req.setEmail(emptyToNull(form.getEmail()));
        req.setRegistrationDate(form.getRegistrationDate());
        req.setRole(form.getRole());
        req.setTicketType(form.getTicketType());
        req.setInterests(csvToList(form.getInterestsCsv()));
        req.setTopic(emptyToNull(form.getTopic()));
        req.setPresentationDurationMin(form.getPresentationDurationMin());
        req.setOrganization(emptyToNull(form.getOrganization()));
        req.setAssignedTasks(csvToList(form.getAssignedTasksCsv()));
        req.setShiftTime(emptyToNull(form.getShiftTime()));
        return req;
    }

    private static ParticipantForm fromResponse(ParticipantResponse p) {
        ParticipantForm form = new ParticipantForm();
        form.setParticipantId(p.participantId());
        form.setEventId(p.eventId());
        form.setFullName(p.fullName());
        form.setEmail(p.email());
        form.setRegistrationDate(p.registrationDate());
        form.setRole(p.role());
        form.setTicketType(p.ticketType());
        form.setInterestsCsv(listToCsv(p.interests()));
        form.setTopic(p.topic());
        form.setPresentationDurationMin(p.presentationDurationMin());
        form.setOrganization(p.organization());
        form.setAssignedTasksCsv(listToCsv(p.assignedTasks()));
        form.setShiftTime(p.shiftTime());
        return form;
    }

    private static List<String> csvToList(String csv) {
        if (csv == null) return null;
        String trimmed = csv.trim();
        if (trimmed.isEmpty()) return null;

        List<String> result = Arrays.stream(trimmed.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .distinct()
                .collect(Collectors.toList());
        return result.isEmpty() ? null : result;
    }

    private static String listToCsv(List<String> list) {
        if (list == null || list.isEmpty()) return "";
        return list.stream()
                .filter(Objects::nonNull)
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.joining(", "));
    }

    private static String emptyToNull(String s) {
        if (s == null) return null;
        String t = s.trim();
        return t.isEmpty() ? null : t;
    }
}
