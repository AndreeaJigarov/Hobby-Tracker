package cloudflight.integra.backend.hub;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/hubs")
public class HubController {
    private final HubService hubService;
    private final HubMapper hubMapper;

    public HubController(HubService hubService, HubMapper hubMapper) {
        this.hubService = hubService;
        this.hubMapper = hubMapper;
    }


}
