package cloudflight.integra.backend.post;

import cloudflight.integra.backend.post.model.PostDto;
import cloudflight.integra.backend.security.CustomUserDetails;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/hubs/{hubId}/posts")
public class PostController {
    private final PostService postService;
    private final PostMapper postMapper;

    public PostController(PostService postService, PostMapper postMapper) {
        this.postService = postService;
        this.postMapper = postMapper;
    }

    @GetMapping
    public List<PostDto> getPosts(@PathVariable Long hubId) {
        return postService.getPostsByHub(hubId).stream()
            .map(postMapper::toDto)
            .toList();
    }

    @PostMapping
    public PostDto createPost(@PathVariable Long hubId, @RequestBody String content) {
        CustomUserDetails userDetails = (CustomUserDetails) SecurityContextHolder.getContext()
            .getAuthentication().getPrincipal();

        return postMapper.toDto(postService.createPost(hubId, content, userDetails.getId()));
    }
}
