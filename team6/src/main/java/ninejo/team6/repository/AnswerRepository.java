package ninejo.team6.repository;

import ninejo.team6.entity.Answer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AnswerRepository extends JpaRepository<Answer, Long> {
    //save, delete, findById, delete already declared in JpaRepository
}
