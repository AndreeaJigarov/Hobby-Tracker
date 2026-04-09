package cloudflight.integra.backend.hub_membership;

import cloudflight.integra.backend.hub.HubMapper;
import cloudflight.integra.backend.hub_membership.model.HubMembership;
import cloudflight.integra.backend.hub_membership.model.HubMembershipDto;
import org.springframework.stereotype.Component;

@Component
public class HubMembershipMapper {
    private final HubMapper hubMapper;

    public HubMembershipMapper(HubMapper hubMapper) {
        this.hubMapper = hubMapper;
    }

    public HubMembershipDto toDto(HubMembership hubMembership, Long currentUserId) {
        return new HubMembershipDto(
            hubMembership.getId(),
            hubMembership.getUserId(),
            this.hubMapper.toDto(hubMembership.getHub(), currentUserId),
            hubMembership.getJoinedAt()
        );
    }

    public HubMembership toEntity(HubMembershipDto hubMembershipDto) {
        return new HubMembership(
            hubMembershipDto.userId(),
            this.hubMapper.toEntity(hubMembershipDto.hubDto())
            );
    }
}
