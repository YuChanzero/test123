package ninejo.team6.controller;

import lombok.RequiredArgsConstructor;
import ninejo.team6.dto.CreateQuestionRequest;
import ninejo.team6.service.QuestionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/question")
@RequiredArgsConstructor
public class QuestionController {
    private final QuestionService questionService;

    @PostMapping("/episode/{episodeId}")
    public void createQuestion(@PathVariable Long episodeId, @RequestBody CreateQuestionRequest request) {
    }

    @PatchMapping("/{questionId}")
    public void updateQuestion(@PathVariable Long questionId, @RequestBody CreateQuestionRequest request) {
    }

    @DeleteMapping("/{questionId}")
    public void deleteQuestion(@PathVariable Long questionId) {
    }
}
