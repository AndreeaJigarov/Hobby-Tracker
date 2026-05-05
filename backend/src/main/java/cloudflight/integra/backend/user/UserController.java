package cloudflight.integra.backend.user;

import cloudflight.integra.backend.security.CustomUserDetails;
import cloudflight.integra.backend.service.UserService;
import cloudflight.integra.backend.user.model.UserDto;
import org.springframework.http.MediaType;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(value = "/users", produces = MediaType.APPLICATION_JSON_VALUE)
public class UserController {
    private final UserService userService;
    private final UserMapper userMapper;

    public UserController(UserService userService, UserMapper userMapper) {
        this.userService = userService;
        this.userMapper = userMapper;
    }

    @GetMapping
    public List<UserDto> getAllUsers() {
        Long currentUserId = getCurrentUserId();

        return this.userService.findAllExceptUserId(currentUserId)
            .stream()
            .map(this.userMapper::toDto)
            .toList();
    }

    private Long getCurrentUserId() {
        CustomUserDetails userDetails = (CustomUserDetails) SecurityContextHolder.getContext()
            .getAuthentication().getPrincipal();
        return userDetails.getId();
    }
}

