package se.findersson.stuce.controller.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/rooms")
public class RoomController {

    @GetMapping("/create")
    public String createRoom() {
        return "rooms/create";
    }

    @GetMapping("/join")
    public String joinRoom() {
        return "rooms/join";
    }
}