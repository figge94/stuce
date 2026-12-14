package se.findersson.stuce.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Pattern;

public class JoinRoomForm {

    @NotBlank(message = "Ange ditt namn.")
    @Size(max = 50, message = "Ditt namn får innehålla högst 50 tecken.")
    private String displayName;

    @NotBlank(message = "Ange en kod till rummer.")
    @Pattern(
            regexp = "[a-zA-Z0-9]{6}",
            message = "Rummets kod ska bestå av sex bokstäver eller siffror."
    )
    private String inviteCode;

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public String getInviteCode() {
        return inviteCode;
    }

    public void setInviteCode(String inviteCode) {
        this.inviteCode = inviteCode;
    }
}