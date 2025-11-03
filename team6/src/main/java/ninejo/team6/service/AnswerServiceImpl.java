package ninejo.team6.service;

import lombok.RequiredArgsConstructor;
import ninejo.team6.dto.AnswerResponse;
import ninejo.team6.dto.CreateAnswerRequest;
import ninejo.team6.dto.UpdateAnswerRequest;
import ninejo.team6.repository.AnswerRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AnswerServiceImpl implements AnswerService {
    private final AnswerRepository answerRepository;

    @Override
    public AnswerResponse createAnswer(Long questionId, CreateAnswerRequest request) {
        return null;
    }

    @Override
    public AnswerResponse updateAnswer(Long answerId, UpdateAnswerRequest request) {
        return null;
    }

    @Override
    public void deleteAnswer(Long answerId) {

    }
}
