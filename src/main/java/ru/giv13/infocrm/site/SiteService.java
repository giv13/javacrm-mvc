package ru.giv13.infocrm.site;

import lombok.RequiredArgsConstructor;
import org.hibernate.ObjectNotFoundException;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SiteService {
    private final ModelMapper mapper;
    private final SiteRepository siteRepository;

    @Transactional(readOnly = true)
    public List<Site> getAll() {
        return siteRepository.findAll();
    }

    public Site create(SiteRequestDto siteRequestDto) {
        Site site = mapper.map(siteRequestDto, Site.class);
        return siteRepository.save(site);
    }

    public Site update(Integer id, SiteRequestDto siteRequestDto) {
        Site site = siteRepository.findById(id).orElseThrow(() -> new ObjectNotFoundException(id, "Site"));
        mapper.map(siteRequestDto, site);
        return siteRepository.save(site);
    }

    public Site delete(Integer id) {
        Site site = siteRepository.findById(id).orElseThrow(() -> new ObjectNotFoundException(id, "Site"));
        siteRepository.deleteById(site.getId());
        return site;
    }
}
