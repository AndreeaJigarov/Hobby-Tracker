package cloudflight.integra.backend.hub;

import cloudflight.integra.backend.hub.model.Hub;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface HubRepository extends JpaRepository<Hub, Long> {
    // Finds hubs where the name contains the search string (case-insensitive)
    List<Hub> findByNameContainingIgnoreCase(String name);
}
