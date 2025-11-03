package ninejo.team6.entity;

import jakarta.persistence.*;

@Entity
public class Follower {
    @Id @GeneratedValue
    private Long id;

    private String userId;

    @ManyToOne(fetch = FetchType.LAZY)
    private SharedStory sharedStory;

    @ManyToOne(fetch = FetchType.LAZY)
    private PublicStory publicStory;
}
