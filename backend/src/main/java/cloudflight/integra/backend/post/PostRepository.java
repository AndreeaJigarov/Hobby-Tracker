package cloudflight.integra.backend.post;

import cloudflight.integra.backend.post.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface    PostRepository extends JpaRepository<Post, Long> {
    // Returneaza postarile unui hub, cele mai noi primele
    List<Post> findAllByHubIdOrderByCreatedAtDesc(Long hubId);
}
