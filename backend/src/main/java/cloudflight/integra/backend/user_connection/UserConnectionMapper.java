package cloudflight.integra.backend.user_connection;

import cloudflight.integra.backend.user.UserMapper;
import cloudflight.integra.backend.user_connection.model.UserConnection;
import cloudflight.integra.backend.user_connection.model.UserConnectionDto;
import org.springframework.stereotype.Component;

@Component
public class UserConnectionMapper {
    private final UserMapper userMapper;

    public UserConnectionMapper(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    public UserConnectionDto toDto(UserConnection connection) {
        return new UserConnectionDto(
            connection.getId(),
            this.userMapper.toDto(connection.getRequester()),
            this.userMapper.toDto(connection.getTarget()),
            connection.getCreatedAt()
        );
    }
}

