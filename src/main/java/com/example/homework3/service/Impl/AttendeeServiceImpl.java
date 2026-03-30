package com.example.homework3.service.Impl;

import com.example.homework3.exception.DuplicateResourceException;
import com.example.homework3.exception.ResourceNotFoundException;
import com.example.homework3.model.entity.Attendee;
import com.example.homework3.model.request.AttendeeRequest;
import com.example.homework3.repository.AttendeeRepository;
import com.example.homework3.service.AttendeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AttendeeServiceImpl implements AttendeeService {

    private final AttendeeRepository attendeeRepository;

    @Override
    public List<Attendee> getAllAttendee(Integer page, Integer size) {
        return attendeeRepository.getAllAttendee(page, size);
    }

    @Override
    public Attendee getAttendeeById(Integer attendeeId) {
        Attendee attendee = attendeeRepository.getAttendeeById(attendeeId);
        if (attendee == null) throw new ResourceNotFoundException("Venue with id "+ attendeeId +" not found");
        return attendee;
    }

    @Override
    public Attendee createAttendee(AttendeeRequest attendeeRequest) {
        if (attendeeRepository.existsByName(attendeeRequest.getAttendeeName())) {
            throw new DuplicateResourceException("Venue name already exists");
        }
        return attendeeRepository.createAttendee(attendeeRequest);
    }

    @Override
    public Attendee deleteAttendeeById(Integer attendeeId) {
        Attendee attendee = attendeeRepository.deleteAttendeeById(attendeeId);
        if (attendee == null) throw new ResourceNotFoundException("Venue with id "+ attendeeId +" not found");
        return attendee;
    }

    @Override
    public Attendee updateAttendeeById(Integer attendeeId, AttendeeRequest attendeeRequest) {
        Attendee attendee = attendeeRepository.updateAttendeeById(attendeeId, attendeeRequest);
        if (attendeeRepository.existsByName(attendeeRequest.getAttendeeName())) {
            throw new DuplicateResourceException("Venue name already exists");
        }
        if (attendee == null) throw new ResourceNotFoundException("Venue with id "+ attendeeId +" not found");
        return attendee;
    }
}
