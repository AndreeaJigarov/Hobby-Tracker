package cloudflight.integra.backend.hub;

import cloudflight.integra.backend.hub.model.HubDto;
import io.swagger.v3.oas.annotations.Operation;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping(value = "/api/hubs", produces = MediaType.APPLICATION_JSON_VALUE)
public class HubController {
    private final HubService hubService;
    private final HubMapper hubMapper;

    public HubController(HubService hubService, HubMapper hubMapper) {
        this.hubService = hubService;
        this.hubMapper = hubMapper;
    }

    @Operation(summary = "Returns hubs with pagination and filtering")
    @GetMapping
    public Page<HubDto> getHubs(
        @RequestParam(required = false) String searchTerm,
        @ParameterObject Pageable pageable
    ) {
        return this.hubService.getAllFiltered(searchTerm, pageable)
            .map(this.hubMapper::toDto);
    }

    @GetMapping("/{id}")
    public HubDto getById(@PathVariable Long id) {
        return this.hubMapper.toDto(this.hubService.getById(id));
    }

    @PostMapping
    public HubDto create(@RequestBody HubDto dto) {
        return this.hubMapper.toDto(this.hubService.create(this.hubMapper.toEntity(dto)));
    }

    @PutMapping("/{id}")
    public HubDto update(@PathVariable Long id, @RequestBody HubDto dto) {
        return this.hubMapper.toDto(this.hubService.update(id, this.hubMapper.toEntity(dto)));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        this.hubService.delete(id);
    }
}

