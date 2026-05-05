package cloudflight.integra.backend.user_connection;

import cloudflight.integra.backend.security.CustomUserDetails;
import cloudflight.integra.backend.user_connection.model.UserConnectionDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping(value = "/connections", produces = MediaType.APPLICATION_JSON_VALUE)
public class UserConnectionController {
    private final UserConnectionService userConnectionService;
    private final UserConnectionMapper userConnectionMapper;

    public UserConnectionController(UserConnectionService userConnectionService,
                                    UserConnectionMapper userConnectionMapper) {
        this.userConnectionService = userConnectionService;
        this.userConnectionMapper = userConnectionMapper;
    }

    // creates a new connection between the authenticated user and a target user
    @PostMapping("/{targetUserId}")
    public UserConnectionDto connect(@PathVariable Long targetUserId) {
        Long requesterId = getCurrentUserId();
        try {
            return this.userConnectionMapper.toDto(this.userConnectionService.connect(requesterId, targetUserId));
        } catch (IllegalArgumentException ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, ex.getMessage());
        } catch (IllegalStateException ex) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, ex.getMessage());
        }
    }

    // removes an existing connection to a specific target user
    @DeleteMapping("/{targetUserId}")
    public void disconnect(@PathVariable Long targetUserId) {
        Long requesterId = getCurrentUserId();
        try {
            this.userConnectionService.disconnect(requesterId, targetUserId);
        } catch (IllegalStateException ex) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, ex.getMessage());
        }
    }

    // retrieves the list of all connections belonging to the authenticated user
    @GetMapping
    public List<UserConnectionDto> getConnections() {
        Long requesterId = getCurrentUserId();
        return this.userConnectionService.getConnections(requesterId)
            .stream()
            .map(this.userConnectionMapper::toDto)
            .toList();
    }

    // helper method to retrieve the unique user id from the security context
    private Long getCurrentUserId() {
        CustomUserDetails userDetails = (CustomUserDetails) SecurityContextHolder.getContext()
            .getAuthentication().getPrincipal();
        return userDetails.getId();
    }
}
