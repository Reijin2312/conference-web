package org.raijin.conference.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class RegistrationId implements Serializable {

    @Column(name = "event_id", length = 20, nullable = false)
    private String eventId;

    @Column(name = "participant_id", length = 20, nullable = false)
    private String participantId;

    public RegistrationId() {}

    public RegistrationId(String eventId, String participantId) {
        this.eventId = eventId;
        this.participantId = participantId;
    }

    public String getEventId() { return eventId; }
    public void setEventId(String eventId) { this.eventId = eventId; }

    public String getParticipantId() { return participantId; }
    public void setParticipantId(String participantId) { this.participantId = participantId; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        RegistrationId that = (RegistrationId) o;
        return Objects.equals(eventId, that.eventId) && Objects.equals(participantId, that.participantId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(eventId, participantId);
    }
}
