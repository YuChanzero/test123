package ninejo.team6.repository;

import ninejo.team6.entity.SharedStory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SharedStoryRepository extends JpaRepository<SharedStory, Long> {
    Optional<SharedStory> findFirstByInviteCode(String inviteCode);
}
