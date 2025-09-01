package ru.giv13.infocrm.site;

import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import ru.giv13.infocrm.site.dto.SiteCreateDto;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SiteService {
    private final ModelMapper mapper;
    private final SiteRepository siteRepository;

    public List<Site> getAll() {
        return siteRepository.findAll();
    }

    public Site create(SiteCreateDto siteCreate) {
        Site site = mapper.map(siteCreate, Site.class);
        return siteRepository.save(site);
    }
}
