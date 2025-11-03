package ninejo.team6.repository;

import ninejo.team6.entity.MemoryCard;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemoryCardRepository extends JpaRepository<MemoryCard, Long> {
    //save, delete, findById, delete already declared in JpaRepository
}
