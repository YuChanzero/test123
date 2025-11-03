package ninejo.team6.service;

import ninejo.team6.dto.CreateStoryRequest;
import ninejo.team6.dto.StoryResponse;
import ninejo.team6.dto.UpdateStoryRequest;

import java.util.List;

public interface StoryCRUDService {
    StoryResponse createStory(String userId, CreateStoryRequest request);
    StoryResponse updateStory(String userId, Long storyId, UpdateStoryRequest request);
    List<StoryResponse> findFollowingStory(String userId);
    void deleteStory(String userId, Long storyId);
}
