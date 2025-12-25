package org.raijin.conference.web;

import org.raijin.conference.dto.ParticipantSearchRow;
import org.raijin.conference.entity.ParticipantRole;
import org.raijin.conference.service.ParticipantService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class SearchWebController {

    private final ParticipantService participants;

    public SearchWebController(ParticipantService participants) {
        this.participants = participants;
    }

    @GetMapping("/search")
    public String search(
            @RequestParam(name = "keyword", required = false) String keyword,
            @RequestParam(name = "eventName", required = false) String eventName,
            @RequestParam(name = "location", required = false) String location,
            @RequestParam(name = "role", required = false) ParticipantRole role,
            Model model
    ) {
        boolean hasAny = (keyword != null && !keyword.isBlank())
                || (eventName != null && !eventName.isBlank())
                || (location != null && !location.isBlank())
                || role != null;

        if (hasAny) {
            List<ParticipantSearchRow> rows = participants.searchJoin(keyword, eventName, location, role);
            model.addAttribute("rows", rows);
        }

        model.addAttribute("keyword", keyword == null ? "" : keyword);
        model.addAttribute("eventName", eventName == null ? "" : eventName);
        model.addAttribute("location", location == null ? "" : location);
        model.addAttribute("role", role);
        model.addAttribute("roles", ParticipantRole.values());

        return "search/participants";
    }
}
