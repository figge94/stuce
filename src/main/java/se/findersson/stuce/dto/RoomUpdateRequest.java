package se.findersson.stuce.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RoomUpdateRequest(

        @NotBlank(message = "Ange ett namn till rummet.")
        @Size(max = 100, message = "Rummets namn får innehålla högst 100 tecken.")
        String name,

        @Size(max = 500, message = "Beskrivningen får innehålla högst 500 tecken.")
        String description
) {
}