package ninejo.team6.entity;
import jakarta.persistence.Entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class PrivateNote extends Note {
    public String userId;

    public static class PrivateNoteBuilder {
        private Long id;
        private String title;
        private String content;
        private String userId;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public PrivateNoteBuilder id(Long id) {
            return null;
        }

        public PrivateNoteBuilder title(String title) {
            return null;
        }

        public PrivateNoteBuilder content(String content) {
            return null;
        }

        public PrivateNoteBuilder userId(String userId) {
            return null;
        }

        public PrivateNoteBuilder createdAt(LocalDateTime createdAt) {
            return null;
        }

        public PrivateNoteBuilder updatedAt(LocalDateTime updatedAt) {
            return null;
        }

        public PrivateNote build() {
            return null;
        }
    }


    public static PrivateNoteBuilder builder() {
        return null;
    }
}
