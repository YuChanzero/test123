package ninejo.team6.repository;

import ninejo.team6.entity.SharedNote;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SharedNoteRepository extends JpaRepository<SharedNote, Long> {
    Optional<SharedNote> findFirstByShareCode(String shareCode);
}
