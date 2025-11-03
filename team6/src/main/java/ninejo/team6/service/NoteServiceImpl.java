package ninejo.team6.service;

import lombok.RequiredArgsConstructor;
import ninejo.team6.dto.CreateNoteRequest;
import ninejo.team6.dto.NoteResponse;
import ninejo.team6.entity.Note;
import ninejo.team6.repository.PrivateNoteRepository;
import ninejo.team6.repository.SharedNoteRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NoteServiceImpl implements NoteService {
    private final SharedNoteRepository sharedNoteRepository;
    private final PrivateNoteRepository privateNoteRepository;
    private final NoteSseService noteSseService;

    @Override
    public NoteResponse createNote(String userId, CreateNoteRequest request) {
        return null;
    }

    @Override
    public NoteResponse updateNote(String userId, Long noteId, CreateNoteRequest request) {
        return null;
    }

    @Override
    public void deleteNote(String userId, Long noteId) {

    }

    @Override
    public String generateShareLink(String userId, Long noteId) {
        return "";
    }

    @Override
    public void acceptShareLink(String userId, String shareLink) {

    }


    @Override
    public void removeSharedUser(String userId, Long noteId, String sharedUserId) {

    }

    @Override
    public String createSnapshot(String userId, Long noteId) {
        return "";
    }

    @Override
    public void restoreSnapshot(String userId, Long noteId, String snapshot) {

    }
}
