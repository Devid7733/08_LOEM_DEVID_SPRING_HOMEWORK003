package com.example.homework3.controller;
import com.example.homework3.model.entity.Venue;
import com.example.homework3.model.request.VenueRequest;
import com.example.homework3.model.response.ApiResponse;
import com.example.homework3.service.VenueService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/venues")
@RequiredArgsConstructor
public class VenueController {

    private final VenueService venueService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Venue>>> getAllVenue(@RequestParam @Positive(message = "must be greater than 0") Integer page, @RequestParam @Positive(message = "must be greater than 0") Integer size) {
        List<Venue> venue = venueService.getAllVenue(page, size);
        ApiResponse<List<Venue>> response = ApiResponse.<List<Venue>>builder()
                .timestamp(LocalDateTime.now())
                .message("Retrieved venues successfully")
                .status("OK")
                .payload(venue)
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/{venueId}")
    public ResponseEntity<ApiResponse<Venue>> getVenueById(@PathVariable @Positive(message = "must be greater than 0") Integer venueId) {

        ApiResponse<Venue> response = ApiResponse.<Venue>builder()
                .timestamp(LocalDateTime.now())
                .message("Retrieved venue successfully")
                .status("OK")
                .payload(venueService.getVenueById(venueId))
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(response);

    }

    @PostMapping
    public ResponseEntity<ApiResponse<Venue>> createVenue(@RequestBody @Valid VenueRequest venueRequest){
        ApiResponse<Venue> response = ApiResponse.<Venue>builder()
                .timestamp(LocalDateTime.now())
                .message("Created venues successfully")
                .status("Created")
                .payload(venueService.createVenue(venueRequest))
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }


    @DeleteMapping("/{venueId}")
    public ResponseEntity<ApiResponse<Venue>> deleteVenueById(@PathVariable @Positive(message = "must be greater than 0") Integer venueId){
         venueService.deleteVenueById(venueId);
        ApiResponse<Venue> response = ApiResponse.<Venue>builder()
                .timestamp(LocalDateTime.now())
                .message("Deleted venue with id " + venueId +" successfully")
                .status("OK")
                .payload(null)
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PutMapping("/{venueId}")
    public ResponseEntity<ApiResponse<Venue>> updateVenuebyId(
            @PathVariable @Positive(message = "must be greater than 0") Integer venueId,
            @RequestBody VenueRequest venueRequest
    ){
        ApiResponse<Venue> response = ApiResponse.<Venue>builder()
                .timestamp(LocalDateTime.now())
                .message("Venue with id " + venueId +" updated successfully")
                .status("OK")
                .payload(venueService.updateVenueById(venueId, venueRequest))
                .build();
        return  ResponseEntity.status(HttpStatus.OK).body(response);
    }


}
