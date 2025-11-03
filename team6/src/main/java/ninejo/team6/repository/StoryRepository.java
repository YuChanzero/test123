package ninejo.team6.repository;

import ninejo.team6.entity.Story;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StoryRepository extends JpaRepository<Story, Long> {

    Optional<Story> findFirstByInviteCode(String inviteCode);
}
