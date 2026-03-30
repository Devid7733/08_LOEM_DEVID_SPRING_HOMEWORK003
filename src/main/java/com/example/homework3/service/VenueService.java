package com.example.homework3.service;
import com.example.homework3.model.entity.Venue;
import com.example.homework3.model.request.VenueRequest;
import com.example.homework3.model.response.ApiResponse;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface VenueService {

     List<Venue> getAllVenue(Integer page, Integer size);

     Venue getVenueById(Integer venueId);

     Venue createVenue(VenueRequest venueRequest);

     Venue deleteVenueById(Integer venueId);

     Venue updateVenueById(Integer venueId, VenueRequest venueRequest);
}
