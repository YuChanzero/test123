package ninejo.team6.controller;

import lombok.RequiredArgsConstructor;
import ninejo.team6.dto.CreateEpisodeRequest;
import ninejo.team6.dto.EpisodeResponse;
import ninejo.team6.dto.UpdateEpisodeRequest;
import ninejo.team6.service.EpisodeCRUDService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/episode")
@RequiredArgsConstructor
public class EpisodeController {
    private final EpisodeCRUDService episodeCRUDService;

    @PostMapping
    public EpisodeResponse createEpisode(String userId, @RequestBody CreateEpisodeRequest request) {
        return null;
    }

    @PatchMapping("/{episodeId}")
    public EpisodeResponse updateEpisode(@PathVariable Long episodeId, @RequestBody UpdateEpisodeRequest request) {
        return null;
    }

    @DeleteMapping("/{episodeId}")
    public void deleteEpisode(@PathVariable Long episodeId) {
    }
}
