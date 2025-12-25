package org.raijin.conference.web.form;

import org.raijin.conference.entity.ParticipantRole;
import org.raijin.conference.entity.TicketType;
import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public class ParticipantForm {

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

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate registrationDate;

    @NotNull
    private ParticipantRole role;

    private TicketType ticketType;

    // comma-separated for the web form
    private String interestsCsv;

    @Size(max = 200)
    private String topic;

    private Integer presentationDurationMin;

    @Size(max = 120)
    private String organization;

    // comma-separated for the web form
    private String assignedTasksCsv;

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

    public String getInterestsCsv() { return interestsCsv; }
    public void setInterestsCsv(String interestsCsv) { this.interestsCsv = interestsCsv; }

    public String getTopic() { return topic; }
    public void setTopic(String topic) { this.topic = topic; }

    public Integer getPresentationDurationMin() { return presentationDurationMin; }
    public void setPresentationDurationMin(Integer presentationDurationMin) { this.presentationDurationMin = presentationDurationMin; }

    public String getOrganization() { return organization; }
    public void setOrganization(String organization) { this.organization = organization; }

    public String getAssignedTasksCsv() { return assignedTasksCsv; }
    public void setAssignedTasksCsv(String assignedTasksCsv) { this.assignedTasksCsv = assignedTasksCsv; }

    public String getShiftTime() { return shiftTime; }
    public void setShiftTime(String shiftTime) { this.shiftTime = shiftTime; }
}
