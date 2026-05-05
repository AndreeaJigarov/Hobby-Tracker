package cloudflight.integra.backend.user;

import cloudflight.integra.backend.models.User;
import cloudflight.integra.backend.user.model.UserDto;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public UserDto toDto(User user) {
        return new UserDto(user.getId(), user.getUsername(), user.getEmail());
    }
}

