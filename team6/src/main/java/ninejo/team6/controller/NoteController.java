package ninejo.team6.controller;

import lombok.RequiredArgsConstructor;
import ninejo.team6.dto.CreateNoteRequest;
import ninejo.team6.dto.NoteResponse;
import ninejo.team6.dto.UpdateNoteRequest;
import ninejo.team6.service.NoteService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@RestController
@RequestMapping("/note")
@RequiredArgsConstructor
public class NoteController {
    private final NoteService noteService;

    @PostMapping
    public NoteResponse createNote(String userId,@RequestBody CreateNoteRequest request) {
        return null;
    }

    @PatchMapping("/{noteId}")
    public NoteResponse updateNote(String userId, @PathVariable Long noteId, @RequestBody UpdateNoteRequest request) {
        return null;
    }

    @DeleteMapping("/{noteId}")
    public void deleteNote(String userId, @PathVariable Long noteId) {
    }

    @DeleteMapping("/{noteId}/sharedUser/{sharedUserId}")
    public String removeSharedUser(String userId, @PathVariable Long noteId, @ModelAttribute String sharedUserId) {
        return null;
    }

    @PostMapping("/{noteId}/generateShareLink")
    public String generateShareLink(String userId,@PathVariable Long noteId) {
        return null;
    }

    @PostMapping("/acceptShareLink")
    public void acceptShareLink(String userId, @ModelAttribute String shareLink) {

    }

    @PostMapping("/{noteId}/snapshot")
    public String createSnapshot(String userId, @PathVariable Long noteId) {
        return null;
    }

    @PostMapping("/{noteId}/snapshot/restore")
    public void restoreSnapshot(String userId, @PathVariable Long noteId, @ModelAttribute String snapshot) {

    }

    @GetMapping("/{noteId}/subscribe")
    public SseEmitter subscribeNoteUpdates(@PathVariable Long noteId) {
        return null;
    }
}
