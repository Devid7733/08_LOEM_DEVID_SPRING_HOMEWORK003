package com.example.homework3.service.Impl;


import com.example.homework3.exception.DuplicateResourceException;
import com.example.homework3.exception.ResourceNotFoundException;
import com.example.homework3.model.entity.Event;
import com.example.homework3.model.request.EventRequest;
import com.example.homework3.repository.EventRepository;
import com.example.homework3.service.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EventServiceImpl implements EventService {

    private final EventRepository eventRepository;

    @Override
    public List<Event> getAllEvent(Integer page, Integer size) {
        return eventRepository.getAllEvent(page, size);
    }

    @Override
    public Event getEventById(Integer eventId) {
        Event event = eventRepository.getEventById(eventId);
        if (event == null) throw new ResourceNotFoundException("Event with id "+ eventId +" not found");
        return event;
    }

    @Override
    public Event createEvent(EventRequest eventRequest) {
        Event event = eventRepository.insertEvent(eventRequest);
        if (eventRepository.existsByName(eventRequest.getEventName())){
            throw new DuplicateResourceException("Event name already exists");
        }
        return event;
    }

    @Override
    public Event updateEvent(Integer eventId, EventRequest eventRequest) {
        Event detail = eventRepository.updateEvent(eventId, eventRequest);
        if (eventRepository.existsByName(eventRequest.getEventName())){
            throw new DuplicateResourceException("Event name already exists");
        }
        return detail;
    }

    @Override
    public Event deleteEvent(Integer eventId) {
         Event event =  eventRepository.deleteEvent(eventId);
         if (event == null) throw new ResourceNotFoundException("Event with id "+ eventId +" not found");
         return event;
    }
}
