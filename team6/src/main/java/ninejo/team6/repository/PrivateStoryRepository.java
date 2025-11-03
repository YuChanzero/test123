package ninejo.team6.repository;

import ninejo.team6.entity.PrivateStory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PrivateStoryRepository extends JpaRepository<PrivateStory, Long> {
    Optional<PrivateStory> findFirstByInviteCode(String inviteCode);
}
