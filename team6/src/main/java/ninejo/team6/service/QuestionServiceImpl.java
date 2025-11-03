package ninejo.team6.service;

import lombok.RequiredArgsConstructor;
import ninejo.team6.dto.CreateQuestionRequest;
import ninejo.team6.dto.UpdateQuestionRequest;
import ninejo.team6.entity.Question;
import ninejo.team6.repository.QuestionRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class QuestionServiceImpl implements QuestionService {
    private final QuestionRepository questionRepository;

    @Override
    public Question createQuestion(Long episodeId, CreateQuestionRequest request) {
        return null;
    }

    @Override
    public Question updateQuestion(Long questionId, UpdateQuestionRequest request) {
        return null;
    }

    @Override
    public void deleteQuestion(Long questionId) {

    }
}
