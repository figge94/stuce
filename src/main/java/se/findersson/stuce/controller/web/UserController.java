package se.findersson.stuce.controller.web;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.server.ResponseStatusException;
import se.findersson.stuce.exception.UserNotFoundException;
import se.findersson.stuce.service.UserService;

@Controller
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Visar användarens profil
    @GetMapping("/{id}")
    public String showProfile(@PathVariable Long id, Model model) {

        try {
            model.addAttribute("user", userService.getUserById(id));

            return "users/profile";

        } catch (UserNotFoundException ex) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, ex.getMessage()
            );
        }
    }
}