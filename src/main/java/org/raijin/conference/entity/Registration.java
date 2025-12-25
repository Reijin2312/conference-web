package org.raijin.conference.entity;

import org.raijin.conference.util.CommaSeparatedStringListConverter;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "registrations")
public class Registration {

    @EmbeddedId
    private RegistrationId id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("eventId")
    @JoinColumn(name = "event_id", nullable = false)
    private Event event;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("participantId")
    @JoinColumn(name = "participant_id", nullable = false)
    private Participant participant;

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

    public Registration() {}

    public Registration(RegistrationId id, Event event, Participant participant, LocalDate registrationDate, ParticipantRole role,
                        TicketType ticketType, List<String> interests, String topic, Integer presentationDurationMin,
                        String organization, List<String> assignedTasks, String shiftTime) {
        this.id = id;
        this.event = event;
        this.participant = participant;
        this.registrationDate = registrationDate;
        this.role = role;
        this.ticketType = ticketType;
        this.interests = interests;
        this.topic = topic;
        this.presentationDurationMin = presentationDurationMin;
        this.organization = organization;
        this.assignedTasks = assignedTasks;
        this.shiftTime = shiftTime;
    }

    public RegistrationId getId() { return id; }
    public void setId(RegistrationId id) { this.id = id; }

    public Event getEvent() { return event; }
    public void setEvent(Event event) { this.event = event; }

    public Participant getParticipant() { return participant; }
    public void setParticipant(Participant participant) { this.participant = participant; }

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
