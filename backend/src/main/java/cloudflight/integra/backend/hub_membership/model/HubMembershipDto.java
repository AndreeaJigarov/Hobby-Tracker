package cloudflight.integra.backend.hub_membership.model;

import cloudflight.integra.backend.hub.model.HubDto;

import java.time.LocalDateTime;

public record HubMembershipDto(Long id, Long userId, HubDto hubDto, LocalDateTime joinedAt) {
}
