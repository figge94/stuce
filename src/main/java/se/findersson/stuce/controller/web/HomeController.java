package se.findersson.stuce.controller.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "index";
    }

    // Tillfällig metod för att testa 403-sidan
    @GetMapping("/test403")
    public String test403() {
        throw new ResponseStatusException(HttpStatus.FORBIDDEN);
    }
}