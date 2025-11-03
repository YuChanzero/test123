package ninejo.team6.repository;

import ninejo.team6.entity.Episode;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EpisodeRepository extends JpaRepository<Episode, Long> {
    //save, delete, findById, delete already declared in JpaRepository
}
