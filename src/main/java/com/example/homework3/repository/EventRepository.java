package com.example.homework3.repository;


import com.example.homework3.model.entity.Event;
import com.example.homework3.model.entity.Venue;
import com.example.homework3.model.request.EventRequest;
import com.example.homework3.model.request.VenueRequest;
import org.apache.ibatis.annotations.*;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface EventRepository {

    @Results(id = "eventResultMap", value = {
            @Result(property = "eventId", column = "event_id", id = true),
            @Result(property = "eventName", column = "event_name"),
            @Result(property = "eventDate", column = "event_date"),
            @Result(
                    property = "venue",
                    column = "venue_id",
                    one = @One(select = "com.example.homework3.repository.VenueRepository.getVenueById")
            ),

            @Result(
                    property = "attendees",
                    column = "event_id",
                    many = @Many(select = "com.example.homework3.repository.EventAttendeeRepository.getAttendeesByEventId")
            )
    })
    @Select("""
        SELECT event_id, event_name, event_date, venue_id  FROM events
        limit #{size}
        offset (#{page} - 1) * #{size}
    """)
    List<Event> getAllEvent(@Param("page") Integer page, @Param("size") Integer size);

    @ResultMap("eventResultMap")
    @Select("""
        SELECT event_id, event_name, event_date, venue_id
        FROM events
        WHERE event_id = #{eventId}
    """)
    Event getEventById(@Param("eventId") Integer eventId);

    @ResultMap("eventResultMap")
    @Select("""
        INSERT INTO events (event_name, event_date, venue_id)
        VALUES (#{req.eventName}, #{req.eventDate}, #{req.venue.venueId})
        returning *;
    """)
    Event insertEvent(@Param("req") EventRequest eventRequest);

    @ResultMap("eventResultMap")
    @Select("""
        UPDATE events
        SET event_name = #{eventName},
            event_date = #{eventDate},
            venue_id = #{venueId}
        WHERE event_id = #{eventId}
        returning *
    """)
    Event updateEvent(Integer eventId, EventRequest eventRequest);

    @ResultMap("eventResultMap")
    @Select("""
        DELETE FROM events
        WHERE event_id = #{eventId}
        returning *;
    """)
    Event deleteEvent(@Param("eventId") Integer eventId);

    @ResultMap("eventResultMap")
    @Select("""
            select count(*) > 0 from events where event_name = #{name}
    """)
    boolean existsByName(String name);


}
