package cloudflight.integra.backend.hub_membership;

import cloudflight.integra.backend.security.CustomUserDetails;
import org.springframework.security.core.Authentication;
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
    public void joinHub(@PathVariable Long hubId, Authentication authentication) {
        Long userId = this.extractUserId(authentication);
        this.hubMembershipService.joinHub(hubId, userId);
    }

    @DeleteMapping("/{hubId}/leave")
    public void leaveHub(@PathVariable Long hubId, Authentication authentication) {
        Long userId = extractUserId(authentication);
        this.hubMembershipService.leaveHub(hubId, userId);
    }

    private Long extractUserId(Authentication authentication) {
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        return userDetails.getId();
    }
}
