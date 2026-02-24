package cloudflight.integra.backend.hub;

import cloudflight.integra.backend.hub.model.HubDto;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/hubs")
public class HubController {
    private final HubService hubService;
    private final HubMapper hubMapper;

    public HubController(HubService hubService, HubMapper hubMapper) {
        this.hubService = hubService;
        this.hubMapper = hubMapper;
    }

    @GetMapping
    public List<HubDto> getAll() {
        return this.hubService.getAll().stream()
            .map(this.hubMapper::toDto)
            .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public HubDto getById(@PathVariable Long id) {
        return this.hubService.getById(id)
            .map(this.hubMapper::toDto)
            .orElse(null);
    }

    @PostMapping
    public HubDto create(@RequestBody HubDto dto) {
        return this.hubMapper.toDto(this.hubService.create(this.hubMapper.toEntity(dto)));
    }

    @PutMapping("/{id}")
    public HubDto update(@PathVariable Long id, @RequestBody HubDto dto) {
        return this.hubService.update(id, this.hubMapper.toEntity(dto))
            .map(this.hubMapper::toDto)
            .orElse(null);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        this.hubService.delete(id);
    }
}
