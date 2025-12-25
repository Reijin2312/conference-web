package org.raijin.conference.dto;

import org.raijin.conference.entity.ParticipantRole;
import org.raijin.conference.entity.TicketType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.List;

public class ParticipantRequest {

    @NotBlank
    @Size(max = 20)
    private String participantId;

    @NotBlank
    @Size(max = 20)
    private String eventId;

    @NotBlank
    @Size(max = 120)
    private String fullName;

    @Size(max = 120)
    private String email;

    private LocalDate registrationDate;

    @NotNull
    private ParticipantRole role;

    private TicketType ticketType;
    private List<String> interests;

    @Size(max = 200)
    private String topic;

    private Integer presentationDurationMin;

    @Size(max = 120)
    private String organization;

    private List<String> assignedTasks;

    @Size(max = 40)
    private String shiftTime;

    public String getParticipantId() { return participantId; }
    public void setParticipantId(String participantId) { this.participantId = participantId; }

    public String getEventId() { return eventId; }
    public void setEventId(String eventId) { this.eventId = eventId; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public LocalDate getRegistrationDate() { return registrationDate; }
    public void setRegistrationDate(LocalDate registrationDate) { this.registrationDate = registrationDate; }

    public ParticipantRole getRole() { return role; }
    public void setRole(ParticipantRole role) { this.role = role; }

    public TicketType getTicketType() { return ticketType; }
    public void setTicketType(TicketType ticketType) { this.ticketType = ticketType; }

    public List<String> getInterests() { return interests; }
    public void setInterests(List<String> interests) { this.interests = interests; }

    public String getTopic() { return topic; }
    public void setTopic(String topic) { this.topic = topic; }

    public Integer getPresentationDurationMin() { return presentationDurationMin; }
    public void setPresentationDurationMin(Integer presentationDurationMin) { this.presentationDurationMin = presentationDurationMin; }

    public String getOrganization() { return organization; }
    public void setOrganization(String organization) { this.organization = organization; }

    public List<String> getAssignedTasks() { return assignedTasks; }
    public void setAssignedTasks(List<String> assignedTasks) { this.assignedTasks = assignedTasks; }

    public String getShiftTime() { return shiftTime; }
    public void setShiftTime(String shiftTime) { this.shiftTime = shiftTime; }
}
