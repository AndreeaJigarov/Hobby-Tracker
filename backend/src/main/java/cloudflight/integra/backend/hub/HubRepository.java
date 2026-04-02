package cloudflight.integra.backend.hub;

import cloudflight.integra.backend.hub.model.Hub;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;


public interface HubRepository extends JpaRepository<Hub, Long> {
    // Finds hubs where the name contains the search string (case-insensitive)
    Page<Hub> findByNameContainingIgnoreCase(String name, Pageable pageable);


}
