package se.findersson.stuce.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserRequest(

        @NotBlank(message = "Ange ditt namn.")
        @Size(max = 50, message = "Ditt namn får innehålla högst 50 tecken.")
        String displayName

) {}