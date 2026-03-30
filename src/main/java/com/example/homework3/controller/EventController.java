package com.example.homework3.controller;
import com.example.homework3.exception.ResourceNotFoundException;
import com.example.homework3.model.entity.Event;
import com.example.homework3.model.request.EventRequest;
import com.example.homework3.model.response.ApiResponse;
import com.example.homework3.service.EventService;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/events")
@RequiredArgsConstructor
public class EventController {

    private final EventService eventService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Event>>> getAllVenue(@RequestParam @Positive(message = "must be greater than 0") Integer page, @RequestParam @Positive(message = "must be greater than 0") Integer size) {
        List<Event> event = eventService.getAllEvent(page, size);
        ApiResponse<List<Event>> response = ApiResponse.<List<Event>>builder()
                .timestamp(LocalDateTime.now())
                .message("Retrieved events successfully")
                .status("OK")
                .payload(event)
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/{eventId}")
    public ResponseEntity<ApiResponse<Event>> getEventById(@PathVariable  @Positive Integer eventId) {
        Event event = eventService.getEventById(eventId);

        ApiResponse<Event> response = ApiResponse.<Event>builder()
                .timestamp(LocalDateTime.now())
                .message("Retrieved event successfully")
                .status("OK")
                .payload(event)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Event>> createEvent(@RequestBody EventRequest eventRequest) {
        Event event = eventService.createEvent(eventRequest);
        if (event == null) throw new ResourceNotFoundException("Event name cannot be blank");
        ApiResponse<Event> response = ApiResponse.<Event>builder()
                .timestamp(LocalDateTime.now())
                .message("Created event successfully")
                .status("CREATED")
                .payload(event)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{eventId}")
    public ResponseEntity<ApiResponse<Event>> updateEvent(
            @PathVariable Integer eventId,
            @RequestBody EventRequest eventRequest
    ) {
        Event updatedEvent = eventService.updateEvent(eventId, eventRequest);

        ApiResponse<Event> response = ApiResponse.<Event>builder()
                .timestamp(LocalDateTime.now())
                .message("Updated event successfully")
                .status("OK")
                .payload(updatedEvent)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/{eventId}")
    public ResponseEntity<ApiResponse<String>> deleteEvent(@PathVariable  @Positive Integer eventId) {
        eventService.deleteEvent(eventId);

        ApiResponse<String> response = ApiResponse.<String>builder()
                .timestamp(LocalDateTime.now())
                .message("Deleted event with id "+ eventId+ "successfully")
                .status("OK")
                .payload(null)
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }





}
