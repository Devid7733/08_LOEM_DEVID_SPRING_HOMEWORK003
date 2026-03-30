package com.example.homework3.service.Impl;

import com.example.homework3.exception.DuplicateResourceException;
import com.example.homework3.exception.ResourceNotFoundException;
import com.example.homework3.model.entity.Venue;
import com.example.homework3.model.request.VenueRequest;
import com.example.homework3.repository.VenueRepository;
import com.example.homework3.service.VenueService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VenueServiceImpl implements VenueService {
    private final VenueRepository venueRepository;

    @Override
    public List<Venue> getAllVenue(Integer page, Integer size) {
        return venueRepository.getAllVenue(page, size);
    }

    @Override
    public Venue getVenueById(Integer venueId) {
        Venue venue = venueRepository.getVenueById(venueId);
        if (venue == null) throw new ResourceNotFoundException("Venue with id "+venueId+" not found");
        return venue;
    }

    @Override
    public Venue createVenue(VenueRequest venueRequest) {
        if (venueRepository.existsByName(venueRequest.getVenueName())) {
            throw new DuplicateResourceException("Venue name already exists");
        }
        return venueRepository.createVenue(venueRequest);
    }

    @Override
    public Venue deleteVenueById(Integer venueId) {
        Venue venue = venueRepository.deleteVenueById(venueId);
        if (venue == null) throw new ResourceNotFoundException("Venue with id "+venueId+" not found");
        return venue;
    }

    @Override
    public Venue updateVenueById(Integer venueId, VenueRequest venueRequest) {
        Venue venue = venueRepository.updateVenueById(venueId, venueRequest);
        if (venueRepository.existsByName(venueRequest.getVenueName())) {
            throw new DuplicateResourceException("Venue name already exists");
        }
        if (venue == null) throw new ResourceNotFoundException("Venue with id "+venueId+" not found");
        return venue;
    }
}
