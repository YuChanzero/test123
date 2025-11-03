package ninejo.team6.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
public class SharedStory extends Story {
    @OneToMany(mappedBy = "sharedStory")
    private List<Follower> followers;

    public static class SharedStoryBuilder {
        private String title;
        private String description;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String inviteCode;

        public SharedStoryBuilder title(String title) {
            return null;
        }

        public SharedStoryBuilder description(String description) {
            return null;
        }

        public SharedStoryBuilder createdAt(LocalDateTime createdAt) {
            return null;
        }

        public SharedStoryBuilder updatedAt(LocalDateTime updatedAt) {
            return null;
        }

        public SharedStoryBuilder inviteCode(String inviteCode) {
            return null;
        }

        public SharedStory build() {
            return null;
        }
    }

    public static SharedStoryBuilder builder() {
        return null;
    }
}
