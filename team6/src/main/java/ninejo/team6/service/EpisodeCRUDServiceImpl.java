package ninejo.team6.service;

import lombok.RequiredArgsConstructor;
import ninejo.team6.dto.CreateEpisodeRequest;
import ninejo.team6.dto.EpisodeResponse;
import ninejo.team6.dto.UpdateEpisodeRequest;
import ninejo.team6.repository.EpisodeRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EpisodeCRUDServiceImpl implements EpisodeCRUDService {
    private final EpisodeRepository episodeRepository;

    @Override
    public EpisodeResponse createEpisode(CreateEpisodeRequest request) {
        return null;
    }

    @Override
    public EpisodeResponse updateEpisode(Long episodeId, UpdateEpisodeRequest request) {
        return null;
    }

    @Override
    public void deleteEpisode(Long episodeId) {

    }

}
