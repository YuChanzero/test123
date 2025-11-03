package ninejo.team6.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
public class Episode {
    @Id
    private Long id;
    private String title;
    private String description;

    @OneToMany(mappedBy = "episode")
    private List<Question> questions;

    @OneToMany(mappedBy = "episode")
    private List<Quiz> quizzes;

    @OneToMany(mappedBy = "episode")
    private List<MemoryCard> memoryCards;

    @ManyToOne(fetch = FetchType.LAZY)
    private Story story;
}
