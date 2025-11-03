package ninejo.team6.controller;

import lombok.RequiredArgsConstructor;
import ninejo.team6.dto.StoryResponse;
import ninejo.team6.dto.UpdateStoryRequest;
import ninejo.team6.service.StoryCRUDService;
import ninejo.team6.service.StoryInviteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/story")
@RequiredArgsConstructor
public class StoryController {
    private final StoryInviteService storyService;
    private final StoryCRUDService storyCRUDService;

    @PostMapping("/{storyId}/invite")
    public String generateInviteCode(String userId, @PathVariable Long storyId) {
        
        return null;
    }

    @GetMapping("/accept/{inviteCode}")
    public void acceptInvite(String userId, @PathVariable String inviteCode) {
    }

    @PatchMapping("/{storyId}")
    public void updateStory(String userId, @PathVariable Long storyId, @RequestBody UpdateStoryRequest updateStoryRequest) {
    }

    @DeleteMapping("/{storyId}")
    public void deleteStory(String userId, @PathVariable Long storyId) {
    }

    @GetMapping("/my")
    public List<StoryResponse> findByStory(String userId) {
        return null;
    }
}
