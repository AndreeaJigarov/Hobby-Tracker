package cloudflight.integra.backend.hub;

import cloudflight.integra.backend.hub.model.HubDto;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<HubDto> getById(@PathVariable Long id) {
        return hubService.getById(id)
            .map(hubMapper::toDto)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<HubDto> create(@RequestBody HubDto dto) {
        HubDto created = hubMapper.toDto(hubService.create(hubMapper.toEntity(dto)));
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<HubDto> update(@PathVariable Long id, @RequestBody HubDto dto) {
        return hubService.update(id, hubMapper.toEntity(dto))
            .map(hubMapper::toDto)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        boolean deleted = hubService.delete(id);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
