package se.findersson.stuce.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import se.findersson.stuce.exception.UserNotFoundException;
import se.findersson.stuce.model.User;
import se.findersson.stuce.repository.UserRepository;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional
    public User createUser(String displayName) {
        return userRepository.save(new User(displayName.trim()));
    }

    @Transactional(readOnly = true)
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Transactional(readOnly = true)
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
    }

    @Transactional
    public User updateUser(Long id, String displayName) {

        User user = getUserById(id);

        // Uppdaterar användarens visningsnamn
        user.setDisplayName(displayName.trim());

        return userRepository.save(user);
    }
}