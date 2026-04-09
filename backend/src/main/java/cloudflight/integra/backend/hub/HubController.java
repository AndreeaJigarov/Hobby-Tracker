package cloudflight.integra.backend.hub;

import cloudflight.integra.backend.hub.model.HubDto;
import cloudflight.integra.backend.security.CustomUserDetails;
import org.springframework.security.core.Authentication;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/hubs")
public class HubController {
    private final HubService hubService;
    private final HubMapper hubMapper;

    public HubController(HubService hubService, HubMapper hubMapper) {
        this.hubService = hubService;
        this.hubMapper = hubMapper;
    }

    @GetMapping(params = "!searchTerm")
    public Page<HubDto> getAll(Authentication authentication, @ParameterObject Pageable pageable) {
        Long userId = this.extractUserId(authentication);
        return this.hubService.getAllFiltered(null, pageable)
            .map(hub -> this.hubMapper.toDto(hub, userId));
    }

    @GetMapping(params = "searchTerm")
    public Page<HubDto> getAllFiltered(
        Authentication authentication,
        @RequestParam String searchTerm,
        @ParameterObject Pageable pageable)
    {
        Long userId = this.extractUserId(authentication);
        return this.hubService.getAllFiltered(searchTerm, pageable)
            .map(hub -> this.hubMapper.toDto(hub, userId));
    }


    @GetMapping("/{id}")
    public HubDto getById(@PathVariable Long id, Authentication authentication) {
        Long userId = this.extractUserId(authentication);
        return this.hubMapper.toDto(this.hubService.getById(id),  userId);
    }

    @PostMapping
    public HubDto create(@RequestBody HubDto dto, Authentication authentication) {
        Long userId = this.extractUserId(authentication);
        return this.hubMapper.toDto(this.hubService.create(this.hubMapper.toEntity(dto)), userId);
    }

    @PutMapping("/{id}")
    public HubDto update(@PathVariable Long id, @RequestBody HubDto dto, Authentication authentication) {
        Long userId = this.extractUserId(authentication);
        return this.hubMapper.toDto(this.hubService.update(id, this.hubMapper.toEntity(dto)), userId);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        this.hubService.delete(id);
    }

    private Long extractUserId(Authentication authentication) {
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        return userDetails.getId();
    }
}
