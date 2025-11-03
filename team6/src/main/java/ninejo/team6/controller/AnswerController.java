package ninejo.team6.controller;

import lombok.RequiredArgsConstructor;
import ninejo.team6.dto.AnswerResponse;
import ninejo.team6.dto.CreateAnswerRequest;
import ninejo.team6.service.AnswerService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/answer")
@RequiredArgsConstructor
public class AnswerController {
    private final AnswerService answerService;

    @PostMapping("/question/{questionId}")
    public AnswerResponse createAnswer(@PathVariable Long questionId, @RequestBody CreateAnswerRequest request) {
        return null;
    }

    @PatchMapping("/{answerId}")
    public AnswerResponse updateAnswer(@PathVariable Long answerId, @RequestBody CreateAnswerRequest request) {
        return null;
    }

    public void deleteAnswer(String answerId) {
    }
}
