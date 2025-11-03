package ninejo.team6.entity;

import jakarta.persistence.Entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
public class SharedNote extends Note {
    private List<String> sharedUsers;
    private String shareCode;

    public void addSharedUser(Long noteId, String userId) {
    }

    public void removeSharedUser(Long noteId, String userId) {
    }

    public void acceptShareLink(String shareLink, String userId){
    }

     public static class SharedNoteBuilder {
        private Long id;
        private String title;
        private String content;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private List<String> sharedUsers;

        public SharedNoteBuilder id(String id) {
            return null;
        }

        public SharedNoteBuilder title(String title) {
            return null;
        }

        public SharedNoteBuilder content(String content) {
            return null;
        }

        public SharedNoteBuilder createdAt(LocalDateTime createdAt) {
            return null;
        }

        public SharedNoteBuilder updatedAt(LocalDateTime updatedAt) {
            return null;
        }

        public SharedNoteBuilder sharedWithUsers(List<String> sharedWithUsers) {
            return null;
        }

        public SharedNote build() {
            return null;
        }
     }

     public static SharedNoteBuilder builder() {
        return null;
     }
}
