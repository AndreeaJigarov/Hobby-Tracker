package cloudflight.integra.backend.service;


import cloudflight.integra.backend.models.User;
import cloudflight.integra.backend.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    // inregistram si criptam parola
    public User registerUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }


    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    public List<User> findAllExceptUserId(Long userId) {
        return this.userRepository.findByIdNotOrderByUsernameAsc(userId);
    }

    public User getById(Long id) {
        return this.userRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("User not found!"));
    }

    public boolean existsById(Long id) {
        return this.userRepository.existsById(id);
    }
}
