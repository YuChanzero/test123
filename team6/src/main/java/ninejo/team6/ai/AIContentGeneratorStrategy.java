package ninejo.team6.ai;

import ninejo.team6.entity.Episode;
import ninejo.team6.entity.MemoryCard;
import ninejo.team6.entity.Quiz;

import java.util.List;

public interface AIContentGeneratorStrategy {
    List<Quiz> generateQuiz(Episode episode, String apikey);
    List<MemoryCard> generateMemoryCard(Episode episode, String apikey);
}
