package com.example.homework3.repository;

import com.example.homework3.model.entity.Attendee;
import com.example.homework3.model.entity.Venue;
import com.example.homework3.model.request.AttendeeRequest;
import com.example.homework3.model.request.VenueRequest;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface AttendeeRepository {

    @Results(id = "attendeeMap", value = {
            @Result(property = "attendeeId", column = "attendee_id"),
            @Result(property = "attendeeName", column = "attendee_name"),

    })


    @Select("""
            select * from attendees
limit #{size}
offset (#{page} - 1) * #{size}
    """)
    List<Attendee> getAllAttendee(@Param("page") Integer page, @Param("size") Integer size);


    @ResultMap("attendeeMap")
    @Select("""
            
select * from attendees where attendee_id = #{attendeeId} 
""")
    Attendee getAttendeeById(Integer attendeeId);


    @ResultMap("attendeeMap")
    @Select("""
    insert into attendees(attendee_name, email)
        values (#{req.attendeeName}, #{req.email})
        returning *
    """)
    Attendee createAttendee(@Param("req") AttendeeRequest attendeeRequest);

    @ResultMap("attendeeMap")
    @Select("""
        delete from attendees
        where attendee_id = #{attendeeId}
        returning *
    """)
    Attendee deleteAttendeeById(Integer attendeeId);


    @ResultMap("attendeeMap")
    @Select("""
        update attendees
        set attendee_name = #{req.attendeeName},
            email = #{req.email}
        where attendee_id = #{id}
        returning *
    """)
    Attendee updateAttendeeById(@Param("id") Integer attendeeId, @Param("req") AttendeeRequest attendeeRequest);

    @Select("""
    select count(*) > 0 from attendees where attendee_name = #{name}
    """)
    boolean existsByName(String name);

}
