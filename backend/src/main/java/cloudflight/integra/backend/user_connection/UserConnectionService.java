package cloudflight.integra.backend.user_connection;

import cloudflight.integra.backend.models.User;
import cloudflight.integra.backend.service.UserService;
import cloudflight.integra.backend.user_connection.model.UserConnection;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserConnectionService {
    private final UserConnectionRepository userConnectionRepository;
    private final UserService userService;

    public UserConnectionService(UserConnectionRepository userConnectionRepository, UserService userService) {
        this.userConnectionRepository = userConnectionRepository;
        this.userService = userService;
    }

    // handles the logic for creating a connection between two users after validating inputs
    public UserConnection connect(Long requesterId, Long targetId) {
        // prevents users from following their own accounts
        if (requesterId.equals(targetId)) {
            throw new IllegalArgumentException("cannot connect to yourself.");
        }

        // ensures the user being followed actually exists in the database
        if (!this.userService.existsById(targetId)) {
            throw new IllegalArgumentException("target user not found.");
        }

        // checks if a connection already exists to avoid duplicate entries
        if (this.userConnectionRepository.existsByRequesterIdAndTargetId(requesterId, targetId)) {
            throw new IllegalStateException("connection already exists.");
        }

        User requester = this.userService.getById(requesterId);
        User target = this.userService.getById(targetId);

        // persists the new connection entity to the database
        return this.userConnectionRepository.save(new UserConnection(requester, target));
    }

    // removes a connection record based on the requester and the target ids
    public void disconnect(Long requesterId, Long targetId) {
        // finds the connection or throws an error if no such relationship exists
        UserConnection connection = this.userConnectionRepository.findByRequesterIdAndTargetId(requesterId, targetId)
            .orElseThrow(() -> new IllegalStateException("connection does not exist."));

        this.userConnectionRepository.delete(connection);
    }

    // returns a list of all connection entities associated with a specific requester
    public List<UserConnection> getConnections(Long requesterId) {
        return this.userConnectionRepository.findAllByRequesterId(requesterId);
    }
}
