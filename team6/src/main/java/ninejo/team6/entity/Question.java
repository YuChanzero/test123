package ninejo.team6.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Setter
@Getter
public class Question {
    @Id
    private Long id;
    private String text;

    @ManyToOne(fetch = FetchType.LAZY)
    private Episode episode;

    @OneToMany(mappedBy = "question")
    private List<Answer> answers;
}
