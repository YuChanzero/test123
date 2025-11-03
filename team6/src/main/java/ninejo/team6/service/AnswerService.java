package ninejo.team6.service;

import ninejo.team6.dto.AnswerResponse;
import ninejo.team6.dto.CreateAnswerRequest;
import ninejo.team6.dto.UpdateAnswerRequest;
import ninejo.team6.entity.Answer;

public interface AnswerService {
    AnswerResponse createAnswer(Long questionId, CreateAnswerRequest request);

    AnswerResponse updateAnswer(Long answerId, UpdateAnswerRequest request);

    void deleteAnswer(Long answerId);
}
