package org.raijin.conference.repository;

import org.raijin.conference.dto.ParticipantSearchRow;
import org.raijin.conference.entity.Participant;
import org.raijin.conference.entity.ParticipantRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ParticipantRepository extends JpaRepository<Participant, String> {

    List<Participant> findByEventIdOrderByRegistrationDateAscParticipantIdAsc(String eventId);

    @Query("""
        select new org.raijin.conference.dto.ParticipantSearchRow(
            p.participantId,
            p.fullName,
            p.role,
            p.email,
            p.registrationDate,
            e.eventId,
            e.name,
            e.eventDate,
            e.location
        )
        from Participant p
        join p.event e
        where (:role is null or p.role = :role)
          and (:keyword is null or :keyword = '' or
                lower(p.participantId) like lower(concat('%', :keyword, '%')) or
                lower(p.fullName) like lower(concat('%', :keyword, '%')) or
                (p.email is not null and lower(p.email) like lower(concat('%', :keyword, '%')))
          )
          and (:eventNameLike is null or :eventNameLike = '' or
                lower(e.name) like lower(concat('%', :eventNameLike, '%'))
          )
          and (:locationLike is null or :locationLike = '' or
                (e.location is not null and lower(e.location) like lower(concat('%', :locationLike, '%')))
          )
        order by p.registrationDate asc, p.participantId asc
    """)
    List<ParticipantSearchRow> searchJoin(
            @Param("keyword") String keyword,
            @Param("eventNameLike") String eventNameLike,
            @Param("locationLike") String locationLike,
            @Param("role") ParticipantRole role
    );
}
