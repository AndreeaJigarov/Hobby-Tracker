package cloudflight.integra.backend.hub_membership;

import cloudflight.integra.backend.hub.HubRepository;
import cloudflight.integra.backend.hub.model.Hub;
import cloudflight.integra.backend.hub_membership.model.HubMembership;
import org.springframework.stereotype.Service;

@Service
public class HubMembershipService {
    private final HubMembershipRepository hubMembershipRepository;
    private final HubRepository hubRepository;

    public HubMembershipService(HubMembershipRepository hubMembershipRepository, HubRepository hubRepository) {
        this.hubMembershipRepository = hubMembershipRepository;
        this.hubRepository = hubRepository;
    }

    public void joinHub(Long hubId, Long userId) {
        if (this.hubMembershipRepository.existsByHubIdAndUserId(hubId, userId)) {
            throw new RuntimeException("Already a member of this hub!");
        }
        Hub hub = hubRepository.findById(hubId)
            .orElseThrow(() -> new RuntimeException("Hub not found!"));
        this.hubMembershipRepository.save(new HubMembership(userId, hub));
    }

    public void leaveHub(Long hubId, Long userId) {
        HubMembership hubMembership = this.hubMembershipRepository.findByHubIdAndUserId(hubId, userId)
            .orElseThrow(() -> new RuntimeException("Not a member of this hub!"));
        this.hubMembershipRepository.delete(hubMembership);
    }
}
