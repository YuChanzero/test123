package ninejo.team6.service;

import lombok.RequiredArgsConstructor;
import ninejo.team6.dto.CreateStoryRequest;
import ninejo.team6.dto.StoryResponse;
import ninejo.team6.dto.UpdateStoryRequest;
import ninejo.team6.repository.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StoryCRUDServiceImpl implements StoryCRUDService {
    private final PrivateStoryRepository privateStoryRepository;
    private final SharedStoryRepository sharedStoryRepository;
    private final PublicStoryRepository publicStoryRepository;
    private final StoryRepository storyRepository;
    private final FollowerRepository followerRepository;


    @Override
    public StoryResponse createStory(String userId, CreateStoryRequest request) {
        return null;
    }

    @Override
    public StoryResponse updateStory(String userId, Long storyId, UpdateStoryRequest request) {
        return null;
    }

    @Override
    public List<StoryResponse> findFollowingStory(String userId) {
        return List.of();
    }

    @Override
    public void deleteStory(String userId, Long storyId) {

    }

}
