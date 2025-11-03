package ninejo.team6.service;

import ninejo.team6.dto.CreateEpisodeRequest;
import ninejo.team6.dto.EpisodeResponse;
import ninejo.team6.dto.UpdateEpisodeRequest;

//TODO: Update UML
public interface EpisodeCRUDService {
    EpisodeResponse createEpisode(CreateEpisodeRequest request);
    EpisodeResponse updateEpisode(Long episodeId, UpdateEpisodeRequest request);
    void deleteEpisode(Long episodeId);
}
