package com.example.homework3.model.request;

import com.example.homework3.model.entity.Attendee;
import com.example.homework3.model.entity.Venue;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EventRequest {
    @NotBlank(message = "Name cannot be blank")
    private String eventName;
    @Future(message = "event date must be in the future")
    private LocalDateTime eventDate;
    private Venue venue;
    private List<Attendee> attendees;
}
