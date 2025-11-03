package ninejo.team6.repository;

import ninejo.team6.entity.Note;
import ninejo.team6.entity.PrivateNote;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PrivateNoteRepository extends JpaRepository<PrivateNote, Long>{
    //save, delete, findById, delete already declared in JpaRepository
    List<Note> findByUserId(String userId);
}
