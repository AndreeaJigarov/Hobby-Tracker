package cloudflight.integra.backend.hub;

import cloudflight.integra.backend.hub.model.Hub;
import cloudflight.integra.backend.hub.model.HubDto;
import org.springframework.stereotype.Component;

@Component
public class HubMapper {
    public HubDto toDto(Hub hub, Long currentUserId) {
        boolean isMember = false;
        int membershipCount = 0;
        if (hub.getMemberships() != null) {
            isMember = hub.getMemberships().stream()
                .anyMatch(hubMembership -> hubMembership.getUserId().equals(currentUserId));
            membershipCount = hub.getMemberships().size();
        }

        return new HubDto(
            hub.getId(),
            hub.getName(),
            hub.getDescription(),
            hub.getIcon(),
            membershipCount,
            isMember);
    }

    public Hub toEntity(HubDto hubDto) {
        return new Hub(hubDto.id(), hubDto.name(), hubDto.description(), hubDto.icon());
    }
}
