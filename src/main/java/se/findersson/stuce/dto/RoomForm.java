package se.findersson.stuce.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RoomForm {

    @NotBlank(message = "Ange ditt namn.")
    @Size(max = 50, message = "Ditt namn får innehålla högst 50 tecken.")
    private String displayName;

    @NotBlank(message = "Ange ett namn på rummet.")
    @Size(max = 100, message = "Rummets namn får innehålla högst 100 tecken.")
    private String name;

    @Size(max = 500, message = "Beskrivningen får innehålla högst 500 tecken.")
    private String description;

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}