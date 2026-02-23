package cloudflight.integra.backend.hub;

import cloudflight.integra.backend.hub.model.Hub;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HubService {
    private final HubRepository hubRepository;

    public HubService(HubRepository hubRepository) {
        this.hubRepository = hubRepository;
    }

    public List<Hub> getAll() {
        return this.hubRepository.findAll();
    }

    public Optional<Hub> getById(Long id) {
        return this.hubRepository.findById(id);
    }

     public Hub create(Hub hub) {
        return this.hubRepository.save(hub);
     }

     public Optional<Hub> update(Long id, Hub hub) {
        if (this.hubRepository.findById(id).isPresent()) {
            hub.setId(id);
            return Optional.of(this.hubRepository.save(hub));
        }
        return Optional.empty();
     }

     public boolean delete(Long id) {
        if (this.hubRepository.findById(id).isPresent()) {
            this.hubRepository.deleteById(id);
            return true;
        }
        return false;
     }
}
