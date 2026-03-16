package cloudflight.integra.backend.hub;

import cloudflight.integra.backend.hub.model.Hub;
import cloudflight.integra.backend.hub.model.HubDto;
import org.springframework.stereotype.Component;

@Component
public class HubMapper {
    public HubDto toDto(Hub hub) {
        return new HubDto(hub.getId(), hub.getName(), hub.getDescription(), hub.getIcon(), hub.getMemberships().size());
    }

    public Hub toEntity(HubDto hubDto) {
        return new Hub(hubDto.id(), hubDto.name(), hubDto.description(), hubDto.icon());
    }
}
