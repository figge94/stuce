package se.findersson.stuce.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RoomRequest(

        @NotBlank(message = "Ange ditt namn.")
        @Size(max = 50, message = "Ditt namn får innehålla högst 50 tecken.")
        String displayName,

        @NotBlank(message = "Ange ett namn på rummet.")
        @Size(max = 100, message = "Rummets namn får innehålla högst 100 tecken.")
        String name,

        @Size(max = 500, message = "Beskrivningen får innehålla högst 500 tecken.")
        String description

) {
}