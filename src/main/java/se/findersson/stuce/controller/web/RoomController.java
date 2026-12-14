package se.findersson.stuce.controller.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.ui.Model;
import se.findersson.stuce.dto.RoomForm;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import se.findersson.stuce.dto.JoinRoomForm;
import org.springframework.web.bind.annotation.RequestParam;
import se.findersson.stuce.service.RoomService;
import se.findersson.stuce.model.Room;
import org.springframework.web.bind.annotation.PathVariable;
import se.findersson.stuce.exception.RoomNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Controller
@RequestMapping("/rooms")
public class RoomController {

    private final RoomService roomService;

    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }

    @GetMapping("/create")
    public String createRoom(Model model) {
        model.addAttribute("roomForm", new RoomForm());
        return "rooms/create";
    }

    @PostMapping("/create")
    public String createRoom(
            @Valid @ModelAttribute("roomForm") RoomForm roomForm,
            BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            return "rooms/create";
        }

        Room room = roomService.createRoom(
                roomForm.getDisplayName(),
                roomForm.getName(),
                roomForm.getDescription()
        );

        return "redirect:/rooms/" + room.getId();
    }

    @GetMapping("/join")
    public String joinRoom(
            @RequestParam(required = false) String code,
            Model model) {

        JoinRoomForm joinRoomForm = new JoinRoomForm();
        joinRoomForm.setInviteCode(code);

        model.addAttribute("joinRoomForm", joinRoomForm);

        return "rooms/join";
    }

    @PostMapping("/join")
    public String joinRoom(
            @Valid @ModelAttribute("joinRoomForm") JoinRoomForm joinRoomForm,
            BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            return "rooms/join";
        }

        try {
            Room room = roomService.joinRoom(
                    joinRoomForm.getDisplayName(),
                    joinRoomForm.getInviteCode()
            );

            return "redirect:/rooms/" + room.getId();

        } catch (IllegalArgumentException e) {
            bindingResult.rejectValue("inviteCode", "invalid", e.getMessage());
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
            // Visa felsidan om rummet saknas
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }
}