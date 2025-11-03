package ninejo.team6.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;

import java.util.List;

@Entity
public class PublicStory extends Story {
    @OneToMany(mappedBy = "publicStory")
    private List<Follower> followers;

    public static class PublicStoryBuilder {
        private String title;
        private String description;
        private String inviteCode;
        private List<Follower> followers;

        public PublicStoryBuilder title(String title) {
            return null;
        }

        public PublicStoryBuilder description(String description) {
            return null;
        }

        public PublicStoryBuilder inviteCode(String inviteCode) {
            return null;
        }

        public PublicStoryBuilder followers(List<Follower> followers) {
            return null;
        }

        public PublicStory build() {
            return null;
        }
    }

    //TODO: UML Update
    public PublicStoryBuilder builder() {
        return null;
    }
}
