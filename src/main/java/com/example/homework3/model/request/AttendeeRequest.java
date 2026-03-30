package com.example.homework3.model.request;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AttendeeRequest {

    @NotBlank(message = "Name cannot be blank")
    private String attendeeName;
    private String email;

}
