package com.example.homework3.repository;

import com.example.homework3.model.entity.Attendee;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface EventAttendeeRepository {

    @Insert("""
        INSERT INTO event_attendee (event_id, attendee_id)
        VALUES (#{eventId}, #{attendeeId})
    """)
    void insertEventAttendee(@Param("eventId") Integer eventId,
                             @Param("attendeeId") Integer attendeeId);

    @Delete("""
        DELETE FROM event_attendee
        WHERE event_id = #{eventId}
          AND attendee_id = #{attendeeId}
    """)
    void deleteEventAttendee(@Param("eventId") Integer eventId,
                             @Param("attendeeId") Integer attendeeId);

    @Select("""
            select *
            from event_attendee
            where event_id = #{eventId}
              and attendee_id = #{attendeeId}
    """)
    boolean existsEventAttendee(@Param("eventId") Integer eventId,
                                @Param("attendeeId") Integer attendeeId);

    @Delete("""
        delete from event_attendee
        where event_id = #{eventId}
    """)
    void deleteAllByEventId(@Param("eventId") Integer eventId);

    @Select("""
        select a.attendee_id,
               a.attendee_name,
               a.email
        from attendees a
        inner join event_attendee ea
            on a.attendee_id = ea.attendee_id
        where ea.event_id = #{eventId}
    """)
    @Results(id = "attendeeResultMap", value = {
            @Result(property = "attendeeId", column = "attendee_id", id = true),
            @Result(property = "attendeeName", column = "attendee_name"),
            @Result(property = "email", column = "email"),
            @Result(property = "phoneNumber", column = "phone_number")
    })
    List<Attendee> getAttendeesByEventId(@Param("eventId") Integer eventId);
}
