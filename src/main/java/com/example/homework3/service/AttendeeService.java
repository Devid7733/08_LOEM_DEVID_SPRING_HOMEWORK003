package com.example.homework3.service;

import com.example.homework3.model.entity.Attendee;
import com.example.homework3.model.request.AttendeeRequest;
import com.example.homework3.model.request.VenueRequest;

import java.util.List;

public interface AttendeeService {

    List<Attendee> getAllAttendee(Integer page, Integer size);

    Attendee getAttendeeById(Integer attendeeId);

    Attendee createAttendee(AttendeeRequest attendeeRequest);

    Attendee deleteAttendeeById(Integer attendeeId);

    Attendee updateAttendeeById(Integer attendeeId, AttendeeRequest attendeeRequest);

}
