package ninejo.team6.service;

import ninejo.team6.dto.CreateQuestionRequest;
import ninejo.team6.dto.UpdateQuestionRequest;
import ninejo.team6.entity.Question;

public interface QuestionService {
    Question createQuestion(Long episodeId, CreateQuestionRequest request);
    Question updateQuestion(Long questionId, UpdateQuestionRequest request);
    void deleteQuestion(Long questionId);
}
