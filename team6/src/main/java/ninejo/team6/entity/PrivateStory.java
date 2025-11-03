package ninejo.team6.entity;

import jakarta.persistence.Entity;

@Entity
public class PrivateStory extends Story {

    public static class PrivateStoryBuilder {
        private String title;
        private String description;
        private String inviteCode;

        public PrivateStoryBuilder setTitle(String title) {
            return null;
        }

        public PrivateStoryBuilder setDescription(String description) {
            return null;
        }

        public PrivateStoryBuilder setInviteCode(String inviteCode) {
            return null;
        }

        public PrivateStory build() {
            return null;
        }
    }

    public static PrivateStoryBuilder builder() {
        return null;
    }
}
