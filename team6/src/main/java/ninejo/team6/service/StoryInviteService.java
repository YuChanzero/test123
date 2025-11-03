package ninejo.team6.service;

public interface StoryInviteService {
    String generateInviteCode(String userid, Long storyId);
    void acceptInvite(String userId, String inviteLink);
}
