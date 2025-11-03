package ninejo.team6.service;

import lombok.RequiredArgsConstructor;
import ninejo.team6.entity.Note;
import ninejo.team6.entity.PrivateNote;
import ninejo.team6.entity.SharedNote;
import ninejo.team6.repository.PrivateNoteRepository;
import ninejo.team6.repository.SharedNoteRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NoteCRUDService {
    private final List<NoteObserver> observers = new ArrayList<>();
    private final PrivateNoteRepository privateNoteRepository;
    private final SharedNoteRepository sharedNoteRepository;

    public void addObserver(Long noteId, SseEmitter sseEmitter) {
    }

    public void removeObserver(NoteObserver observer) {
    }

    public void notifyObserversBy(Note note) {
    }
}
