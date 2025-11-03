package ninejo.team6.entity;

import jakarta.persistence.*;

@Entity
public class MemoryCard {
    @Id @GeneratedValue
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    private Episode episode;

    public static class MemoryCardBuilder{}
}
