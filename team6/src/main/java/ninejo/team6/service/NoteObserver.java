package ninejo.team6.service;

import lombok.AllArgsConstructor;
import ninejo.team6.entity.Note;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.util.function.Consumer;

public class NoteObserver {
    private Long noteId;
    private SseEmitter sseEmitter;
    private Consumer<Note> onNoteUpdated;

    public void invoke() {

    }
}
