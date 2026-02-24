package cloudflight.integra.backend.hub;

import cloudflight.integra.backend.hub.model.Hub;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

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
    public Optional<Hub> getById(Long id) {
        return this.hubRepository.findById(id);
    }

     public Hub create(Hub hub) {
        hub.setId(null);
        return this.hubRepository.save(hub);
     }

     public Optional<Hub> update(Long id, Hub hub) {
         return this.hubRepository.findById(id)
             .map(existing -> {
                 existing.setName(hub.getName());
                 existing.setDescription(hub.getDescription());
                 existing.setIcon(hub.getIcon());
                 return hubRepository.save(existing);
             });
     }

     public boolean delete(Long id) {
         return this.hubRepository.findById(id)
             .map(existing -> {
                 this.hubRepository.deleteById(id);
                 return true;
             })
             .orElse(false);
     }
}
