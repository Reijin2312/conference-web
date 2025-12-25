package org.raijin.conference.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "events")
public class Event {

    @Id
    @Column(name = "event_id", length = 20, nullable = false)
    private String eventId;

    @Column(name = "name", length = 120, nullable = false)
    private String name;

    @Column(name = "event_date")
    private LocalDate eventDate;

    @Column(name = "location", length = 120)
    private String location;

    @JsonIgnore
    @OneToMany(mappedBy = "event", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Participant> participants = new ArrayList<>();

    public Event() {}

    public Event(String eventId, String name, LocalDate eventDate, String location) {
        this.eventId = eventId;
        this.name = name;
        this.eventDate = eventDate;
        this.location = location;
    }

    public String getEventId() { return eventId; }
    public void setEventId(String eventId) { this.eventId = eventId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getEventDate() { return eventDate; }
    public void setEventDate(LocalDate eventDate) { this.eventDate = eventDate; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public List<Participant> getParticipants() { return participants; }
    public void setParticipants(List<Participant> participants) { this.participants = participants; }
}
