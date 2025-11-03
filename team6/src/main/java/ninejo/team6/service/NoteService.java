package ninejo.team6.service;

import ninejo.team6.dto.CreateNoteRequest;
import ninejo.team6.dto.NoteResponse;
import ninejo.team6.entity.Note;



public interface NoteService {
    NoteResponse createNote(String userId, CreateNoteRequest request);
    NoteResponse updateNote(String userId, Long noteId, CreateNoteRequest request);
    void deleteNote(String userId, Long noteId);
    String generateShareLink(String userId, Long noteId);
    void acceptShareLink(String userId, String shareLink);
    void removeSharedUser(String userId, Long noteId, String sharedUserId);

    String createSnapshot(String userId, Long noteId);
    void restoreSnapshot(String userId, Long noteId, String snapshot);
}
