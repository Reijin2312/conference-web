package org.raijin.conference.repository;

import org.raijin.conference.dto.ParticipantSearchRow;
import org.raijin.conference.entity.ParticipantRole;
import org.raijin.conference.entity.Registration;
import org.raijin.conference.entity.RegistrationId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RegistrationRepository extends JpaRepository<Registration, RegistrationId> {

    List<Registration> findByEvent_EventIdOrderByRegistrationDateAscId_ParticipantIdAsc(String eventId);

    List<Registration> findByParticipant_ParticipantIdOrderByRegistrationDateAscId_EventIdAsc(String participantId);

    @Query("select new org.raijin.conference.dto.ParticipantSearchRow(" +
            "p.participantId, p.fullName, r.role, p.email, r.registrationDate, " +
            "e.eventId, e.name, e.eventDate, e.location) " +
            "from Registration r join r.participant p join r.event e " +
            "where " +
            "(:kw is null or :kw = '' or " +
            "lower(p.fullName) like lower(concat('%', :kw, '%')) or " +
            "lower(p.email) like lower(concat('%', :kw, '%')) or " +
            "lower(p.participantId) like lower(concat('%', :kw, '%'))) " +
            "and (:eventName is null or :eventName = '' or lower(e.name) like lower(concat('%', :eventName, '%'))) " +
            "and (:location is null or :location = '' or lower(e.location) like lower(concat('%', :location, '%'))) " +
            "and (:role is null or r.role = :role) " +
            "order by e.eventDate, e.eventId, r.registrationDate, p.participantId")
    List<ParticipantSearchRow> searchJoin(
            @Param("kw") String keyword,
            @Param("eventName") String eventNameLike,
            @Param("location") String locationLike,
            @Param("role") ParticipantRole role
    );
}
