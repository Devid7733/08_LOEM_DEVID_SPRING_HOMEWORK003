package com.example.homework3.service;

import com.example.homework3.model.entity.Event;
import com.example.homework3.model.request.EventRequest;
import jakarta.validation.constraints.Positive;

import java.util.List;

public interface EventService {

    List<Event> getAllEvent(Integer page,  Integer size);
    Event getEventById(Integer eventId);
    Event createEvent(EventRequest eventRequest);
    Event updateEvent(Integer eventId, EventRequest eventRequest);
    Event deleteEvent(Integer eventId);
}
