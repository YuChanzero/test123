package ninejo.team6.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Answer {
    @Id
    private Long id;
    private String content;

    @ManyToOne(fetch = FetchType.LAZY)
    private Question question;
}
