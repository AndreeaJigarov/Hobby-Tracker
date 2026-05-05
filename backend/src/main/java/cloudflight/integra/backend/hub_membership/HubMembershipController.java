package cloudflight.integra.backend.hub_membership;

import cloudflight.integra.backend.security.CustomUserDetails;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/hubs")
public class HubMembershipController {
    private final HubMembershipService hubMembershipService;
    private final HubMembershipMapper hubMembershipMapper;

    public HubMembershipController(HubMembershipService membershipService, HubMembershipMapper hubMembershipMapper) {
        this.hubMembershipService = membershipService;
        this.hubMembershipMapper = hubMembershipMapper;
    }

    @PostMapping("/{hubId}/join")
    public void joinHub(@PathVariable Long hubId) {
        Long userId = this.getCurrentUserId();
        this.hubMembershipService.joinHub(hubId, userId);
    }

    @DeleteMapping("/{hubId}/leave")
    public void leaveHub(@PathVariable Long hubId) {
        Long userId = getCurrentUserId();
        this.hubMembershipService.leaveHub(hubId, userId);
    }

    private Long getCurrentUserId() {
        CustomUserDetails userDetails = (CustomUserDetails) SecurityContextHolder.getContext()
            .getAuthentication().getPrincipal();
        return userDetails.getId();
    }
}
