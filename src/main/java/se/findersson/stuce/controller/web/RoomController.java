package se.findersson.stuce.controller.web;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import se.findersson.stuce.dto.JoinRoomForm;
import se.findersson.stuce.dto.RoomForm;
import se.findersson.stuce.exception.InvalidInviteCodeException;
import se.findersson.stuce.exception.RoomNotFoundException;
import se.findersson.stuce.model.Room;
import se.findersson.stuce.service.RoomService;
import se.findersson.stuce.dto.RoomEditForm;
import jakarta.servlet.http.HttpSession;
import se.findersson.stuce.dto.RoomJoinResult;
import se.findersson.stuce.service.SessionService;

@Controller
@RequestMapping("/rooms")
public class RoomController {

    private final RoomService roomService;
    private final SessionService sessionService;

    public RoomController(
            RoomService roomService,
            SessionService sessionService) {

        this.roomService = roomService;
        this.sessionService = sessionService;
    }

    @GetMapping("/create")
    public String createRoom(Model model) {
        model.addAttribute("roomForm", new RoomForm());
        return "rooms/create";
    }

    @PostMapping("/create")
    public String createRoom(
            @Valid @ModelAttribute("roomForm") RoomForm roomForm,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes,
            HttpSession session) {

        if (bindingResult.hasErrors()) {
            return "rooms/create";
        }

        // Hämtar befintlig användare från sessionen
        Long userId = sessionService.getCurrentUserId(session);

        RoomJoinResult result = roomService.createRoom(
                userId,
                roomForm.getDisplayName(),
                roomForm.getName(),
                roomForm.getDescription()
        );

        // Sparar användaren i sessionen
        sessionService.setCurrentUser(session, result.userId());

        redirectAttributes.addFlashAttribute(
                "successMessage", "Ditt rum har skapats!"
        );

        return "redirect:/rooms/" + result.room().getId();
    }

    @GetMapping("/join")
    public String joinRoom(
            @RequestParam(required = false) String code,
            Model model) {

        // Förifyller rumskoden från startsidan
        JoinRoomForm joinRoomForm = new JoinRoomForm();
        joinRoomForm.setInviteCode(code);

        model.addAttribute("joinRoomForm", joinRoomForm);

        return "rooms/join";
    }

    @PostMapping("/join")
    public String joinRoom(
            @Valid @ModelAttribute("joinRoomForm") JoinRoomForm joinRoomForm,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes,
            HttpSession session) {

        if (bindingResult.hasErrors()) {
            return "rooms/join";
        }

        try {
            Long userId = sessionService.getCurrentUserId(session);

            RoomJoinResult result = roomService.joinRoom(
                    userId,
                    joinRoomForm.getDisplayName(),
                    joinRoomForm.getInviteCode()
            );

            // Sparar användaren i sessionen
            sessionService.setCurrentUser(session, result.userId());

            redirectAttributes.addFlashAttribute(
                    "successMessage", "Du har anslutit till rummet!"
            );

            return "redirect:/rooms/" + result.room().getId();

        } catch (InvalidInviteCodeException e) {
            bindingResult.rejectValue(
                    "inviteCode", "invalid", e.getMessage()
            );

            return "rooms/join";
        }
    }

    @GetMapping
    public String listRooms(Model model) {
        model.addAttribute("rooms", roomService.findAll());

        return "rooms/list";
    }

    @GetMapping("/{id}")
    public String showRoom(@PathVariable Long id, Model model) {

        try {
            model.addAttribute("room", roomService.getRoomById(id));

            return "rooms/details";

        } catch (RoomNotFoundException e) {
            // Visar 404-sidan om rummet saknas
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, e.getMessage()
            );
        }
    }

    // Visar formuläret med befintliga rumsuppgifter
    @GetMapping("/{id}/edit")
    public String editRoom(@PathVariable Long id, Model model) {

        try {
            Room room = roomService.getRoomById(id);

            RoomEditForm form = new RoomEditForm();
            form.setName(room.getName());
            form.setDescription(room.getDescription());

            model.addAttribute("room", room);
            model.addAttribute("roomEditForm", form);

            return "rooms/edit";

        } catch (RoomNotFoundException ex) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, ex.getMessage()
            );
        }
    }

    // Sparar ändrade rumsuppgifter
    @PostMapping("/{id}/edit")
    public String editRoom(
            @PathVariable Long id,
            @Valid @ModelAttribute("roomEditForm") RoomEditForm form,
            BindingResult bindingResult,
            Model model,
            RedirectAttributes redirectAttributes) {

        try {
            if (bindingResult.hasErrors()) {
                model.addAttribute("room", roomService.getRoomById(id));
                return "rooms/edit";
            }

            roomService.updateRoom(
                    id,
                    form.getName(),
                    form.getDescription()
            );

            redirectAttributes.addFlashAttribute(
                    "successMessage", "Rummet har uppdaterats!"
            );

            return "redirect:/rooms/" + id;

        } catch (RoomNotFoundException ex) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, ex.getMessage()
            );
        }
    }

    // Raderar rummet och återgår till rumslistan
    @PostMapping("/{id}/delete")
    public String deleteRoom(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        try {
            roomService.deleteRoom(id);

            redirectAttributes.addFlashAttribute(
                    "successMessage", "Rummet har raderats."
            );

            return "redirect:/rooms";

        } catch (RoomNotFoundException ex) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, ex.getMessage()
            );
        }
    }
}