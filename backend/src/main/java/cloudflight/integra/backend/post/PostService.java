package cloudflight.integra.backend.post;

import cloudflight.integra.backend.hub.HubRepository;
import cloudflight.integra.backend.hub.model.Hub;
import cloudflight.integra.backend.post.model.Post;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PostService {
    private final PostRepository postRepository;
    private final HubRepository hubRepository;

    public PostService(PostRepository postRepository, HubRepository hubRepository) {
        this.postRepository = postRepository;
        this.hubRepository = hubRepository;
    }

    @Transactional(readOnly = true)
    public List<Post> getPostsByHub(Long hubId) {
        return postRepository.findAllByHubIdOrderByCreatedAtDesc(hubId);
    }

    @Transactional
    public Post createPost(Long hubId, String content, Long userId) {
        Hub hub = hubRepository.findById(hubId)
            .orElseThrow(() -> new RuntimeException("Hub not found"));

        Post post = new Post();
        post.setContent(content);
        post.setHub(hub);
        post.setUserId(userId);
        post.setCreatedAt(LocalDateTime.now());

        return postRepository.save(post);
    }
}
