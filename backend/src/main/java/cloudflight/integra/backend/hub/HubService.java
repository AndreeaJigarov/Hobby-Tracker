package cloudflight.integra.backend.hub;

import cloudflight.integra.backend.hub.model.Hub;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class HubService {
    private final HubRepository hubRepository;

    public HubService(HubRepository hubRepository) {
        this.hubRepository = hubRepository;
    }

    @Transactional(readOnly = true)
    public List<Hub> getAll() {
        return this.hubRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Page<Hub> getAllFiltered(String searchTerm, Pageable pageable) {
        if (searchTerm != null && !searchTerm.isBlank()) {
            return this.hubRepository.findByNameContainingIgnoreCase(searchTerm, pageable);
        }
        return this.hubRepository.findAll(pageable);
    }

    @Transactional(readOnly = true)
    public Hub getById(Long id) {
        return this.hubRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Hub with id " + id + " not found."));
    }

    public Hub create(Hub hub) {
        hub.setId(null);
        return this.hubRepository.save(hub);
    }

    public Hub update(Long id, Hub hub) {
        Hub existing = this.hubRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Hub with id " + id + " not found."));
        existing.setName(hub.getName());
        existing.setDescription(hub.getDescription());
        existing.setIcon(hub.getIcon());
        return this.hubRepository.save(existing);
    }

    public void delete(Long id) {
        Hub existing = this.hubRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Hub with id " + id + " not found."));
        this.hubRepository.delete(existing);
    }
}
