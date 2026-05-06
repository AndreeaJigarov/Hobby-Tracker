package cloudflight.integra.backend.post;
import cloudflight.integra.backend.models.User;
import cloudflight.integra.backend.post.model.Post;
import cloudflight.integra.backend.post.model.PostDto;
import cloudflight.integra.backend.repository.UserRepository;
import org.springframework.stereotype.Component;

@Component
public class PostMapper {
    private final UserRepository userRepository;

    public PostMapper(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public PostDto toDto(Post post) {
        String username = userRepository.findById(post.getUserId())
            .map(User::getUsername)
            .orElse("Unknown");

        return new PostDto(
            post.getId(),
            post.getContent(),
            post.getCreatedAt(),
            post.getUserId(),
            username
        );
    }
}
