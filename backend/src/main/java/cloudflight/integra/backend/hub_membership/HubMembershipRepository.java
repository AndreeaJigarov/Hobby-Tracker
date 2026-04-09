package cloudflight.integra.backend.hub_membership;

import cloudflight.integra.backend.hub_membership.model.HubMembership;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface HubMembershipRepository extends JpaRepository<HubMembership, Long> {
    boolean existsByHubIdAndUserId(Long hubId, Long userId);
    Optional<HubMembership> findByHubIdAndUserId(Long hubId, Long userId);
}
