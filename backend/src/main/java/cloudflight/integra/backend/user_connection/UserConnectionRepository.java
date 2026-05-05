package cloudflight.integra.backend.user_connection;

import cloudflight.integra.backend.user_connection.model.UserConnection;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserConnectionRepository extends JpaRepository<UserConnection, Long> {
    boolean existsByRequesterIdAndTargetId(Long requesterId, Long targetId);

    Optional<UserConnection> findByRequesterIdAndTargetId(Long requesterId, Long targetId);

    List<UserConnection> findAllByRequesterId(Long requesterId);
}

