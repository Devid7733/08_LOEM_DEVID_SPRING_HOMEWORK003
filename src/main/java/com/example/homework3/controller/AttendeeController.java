package com.example.homework3.controller;
import com.example.homework3.model.entity.Attendee;
import com.example.homework3.model.request.AttendeeRequest;
import com.example.homework3.model.response.ApiResponse;
import com.example.homework3.service.AttendeeService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/attendees")
@RequiredArgsConstructor
public class AttendeeController {

    private final AttendeeService attendeeService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Attendee>>> getAllAttendee(@RequestParam @Positive(message = "must be greater than 0") Integer page, @RequestParam @Positive(message = "must be greater than 0") Integer size) {
        List<Attendee> attendee = attendeeService.getAllAttendee(page, size);
        ApiResponse<List<Attendee>> response = ApiResponse.<List<Attendee>>builder()
                .timestamp(LocalDateTime.now())
                .message("Retrieved attendees successfully")
                .status("OK")
                .payload(attendee)
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/{attendeeId}")
    public ResponseEntity<ApiResponse<Attendee>> getAttendeeById(@PathVariable @Positive(message = "must be greater than 0") Integer attendeeId) {

        ApiResponse<Attendee> response = ApiResponse.<Attendee>builder()
                .timestamp(LocalDateTime.now())
                .message("Retrieved attendee successfully")
                .status("OK")
                .payload(attendeeService.getAttendeeById(attendeeId))
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(response);

    }

    @PostMapping
    public ResponseEntity<ApiResponse<Attendee>> createAttendee(@RequestBody @Valid AttendeeRequest attendeeRequest){
        ApiResponse<Attendee> response = ApiResponse.<Attendee>builder()
                .timestamp(LocalDateTime.now())
                .message("Created attendee successfully")
                .status("Created")
                .payload(attendeeService.createAttendee(attendeeRequest))
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }


    @DeleteMapping("/{attendeeId}")
    public ResponseEntity<ApiResponse<Attendee>> deleteAttendeeById(@PathVariable @Positive(message = "must be greater than 0") Integer attendeeId){
        attendeeService.deleteAttendeeById(attendeeId);
        ApiResponse<Attendee> response = ApiResponse.<Attendee>builder()
                .timestamp(LocalDateTime.now())
                .message("Deleted attendee with id " + attendeeId +" successfully")
                .status("OK")
                .payload(null)
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PutMapping("/{attendeeId}")
    public ResponseEntity<ApiResponse<Attendee>> updateAttendeebyId(
            @PathVariable @Positive(message = "must be greater than 0") Integer attendeeId,
            @RequestBody AttendeeRequest attendeeRequest
    ){
        ApiResponse<Attendee> response = ApiResponse.<Attendee>builder()
                .timestamp(LocalDateTime.now())
                .message("Attendee with id " + attendeeId +" updated successfully")
                .status("OK")
                .payload(attendeeService.updateAttendeeById(attendeeId, attendeeRequest))
                .build();
        return  ResponseEntity.status(HttpStatus.OK).body(response);
    }

}
