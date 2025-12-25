package org.raijin.conference.web;

import org.raijin.conference.dto.EventRequest;
import org.raijin.conference.dto.EventResponse;
import org.raijin.conference.dto.ParticipantResponse;
import org.raijin.conference.service.EventService;
import org.raijin.conference.service.ParticipantService;
import org.raijin.conference.web.form.EventForm;
import org.raijin.conference.web.view.EventForecastView;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/events")
public class EventsWebController {

    private final EventService events;
    private final ParticipantService participants;

    public EventsWebController(EventService events, ParticipantService participants) {
        this.events = events;
        this.participants = participants;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("events", events.list());
        return "events/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("eventForm", new EventForm());
        model.addAttribute("mode", "create");
        return "events/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("eventForm") EventForm form, BindingResult binding, Model model) {
        if (binding.hasErrors()) {
            model.addAttribute("mode", "create");
            return "events/form";
        }
        EventRequest req = new EventRequest();
        req.setEventId(form.getEventId());
        req.setName(form.getName());
        req.setEventDate(form.getEventDate());
        req.setLocation(form.getLocation());
        events.create(req);
        return "redirect:/events";
    }

    @GetMapping("/{eventId}/edit")
    public String editForm(@PathVariable("eventId") String eventId, Model model) {
        EventResponse e = events.get(eventId);
        EventForm form = new EventForm();
        form.setEventId(e.eventId());
        form.setName(e.name());
        form.setEventDate(e.eventDate());
        form.setLocation(e.location());

        model.addAttribute("eventForm", form);
        model.addAttribute("mode", "edit");
        return "events/form";
    }

    @PostMapping("/{eventId}")
    public String update(@PathVariable("eventId") String eventId, @Valid @ModelAttribute("eventForm") EventForm form, BindingResult binding, Model model) {
        if (binding.hasErrors()) {
            model.addAttribute("mode", "edit");
            return "events/form";
        }
        EventRequest req = new EventRequest();
        req.setEventId(eventId);
        req.setName(form.getName());
        req.setEventDate(form.getEventDate());
        req.setLocation(form.getLocation());
        events.update(eventId, req);
        return "redirect:/events";
    }

    @PostMapping("/{eventId}/delete")
    public String delete(@PathVariable("eventId") String eventId) {
        events.delete(eventId);
        return "redirect:/events";
    }

    @GetMapping("/{eventId}/participants")
    public String participantsByEvent(@PathVariable("eventId") String eventId, Model model) {
        EventResponse event = events.get(eventId);
        List<ParticipantResponse> list = participants.listByEvent(eventId);
        model.addAttribute("event", event);
        model.addAttribute("participants", list);
        model.addAttribute("forecast", buildForecast(event, list));
        return "events/participants";
    }

    private static EventForecastView buildForecast(EventResponse event, List<ParticipantResponse> participants) {
        TreeMap<LocalDate, Long> countsByDate = participants.stream()
                .map(ParticipantResponse::registrationDate)
                .filter(date -> date != null)
                .collect(Collectors.groupingBy(date -> date, TreeMap::new, Collectors.counting()));

        if (countsByDate.isEmpty()) {
            return new EventForecastView(false, "NO_REG_DATES", null, null, 0, 0, 0.0, 0.0, event.eventDate(), 0);
        }

        LocalDate start = countsByDate.firstKey();
        LocalDate end = countsByDate.lastKey();
        int points = countsByDate.size();
        int usedParticipants = countsByDate.values().stream().mapToInt(Long::intValue).sum();

        if (points < 2) {
            return new EventForecastView(false, "NOT_ENOUGH_POINTS", start, end, points, usedParticipants, 0.0, 0.0, event.eventDate(), 0);
        }

        LocalDate targetDate = event.eventDate();
        if (targetDate == null) {
            return new EventForecastView(false, "NO_EVENT_DATE", start, end, points, usedParticipants, 0.0, 0.0, null, 0);
        }

        if (targetDate.isBefore(start)) {
            return new EventForecastView(false, "EVENT_BEFORE_START", start, end, points, usedParticipants, 0.0, 0.0, targetDate, 0);
        }

        double sumX = 0.0;
        double sumY = 0.0;
        double sumXY = 0.0;
        double sumXX = 0.0;
        long cumulative = 0L;

        for (Map.Entry<LocalDate, Long> entry : countsByDate.entrySet()) {
            cumulative += entry.getValue();
            double x = ChronoUnit.DAYS.between(start, entry.getKey());
            double y = cumulative;

            sumX += x;
            sumY += y;
            sumXY += x * y;
            sumXX += x * x;
        }

        double denom = points * sumXX - sumX * sumX;
        if (denom == 0.0) {
            return new EventForecastView(false, "NO_VARIANCE", start, end, points, usedParticipants, 0.0, 0.0, targetDate, 0);
        }

        double slope = (points * sumXY - sumX * sumY) / denom;
        double intercept = (sumY - slope * sumX) / points;
        double xTarget = ChronoUnit.DAYS.between(start, targetDate);
        double yTarget = intercept + slope * xTarget;
        int predictedTotal = (int) Math.round(Math.max(0.0, yTarget));

        double slopeRounded = round2(slope);
        double interceptRounded = round2(intercept);
        return new EventForecastView(true, "OK", start, end, points, usedParticipants, slopeRounded, interceptRounded, targetDate, predictedTotal);
    }

    private static double round2(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
