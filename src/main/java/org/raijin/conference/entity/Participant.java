package org.raijin.conference.entity;

import jakarta.persistence.*;
import org.raijin.conference.util.CommaSeparatedStringListConverter;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "participants")
public class Participant {

    @Id
    @Column(name = "participant_id", length = 20, nullable = false)
    private String participantId;

    @Column(name = "event_id", length = 20, nullable = false)
    private String eventId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "event_id", nullable = false, insertable = false, updatable = false)
    private Event event;

    @Column(name = "full_name", length = 120, nullable = false)
    private String fullName;

    @Column(name = "email", length = 120)
    private String email;

    @Column(name = "registration_date")
    private LocalDate registrationDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "role", length = 20, nullable = false)
    private ParticipantRole role;

    @Enumerated(EnumType.STRING)
    @Column(name = "ticket_type", length = 20)
    private TicketType ticketType;

    @Convert(converter = CommaSeparatedStringListConverter.class)
    @Column(name = "interests", columnDefinition = "TEXT")
    private List<String> interests;

    @Column(name = "topic", length = 200)
    private String topic;

    @Column(name = "presentation_duration_min")
    private Integer presentationDurationMin;

    @Column(name = "organization", length = 120)
    private String organization;

    @Convert(converter = CommaSeparatedStringListConverter.class)
    @Column(name = "assigned_tasks", columnDefinition = "TEXT")
    private List<String> assignedTasks;

    @Column(name = "shift_time", length = 40)
    private String shiftTime;

    public Participant() {}

    public String getParticipantId() { return participantId; }
    public void setParticipantId(String participantId) { this.participantId = participantId; }

    public String getEventId() { return eventId; }
    public void setEventId(String eventId) { this.eventId = eventId; }

    public Event getEvent() { return event; }
    public void setEvent(Event event) { this.event = event; }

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
