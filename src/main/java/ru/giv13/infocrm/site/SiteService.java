package ru.giv13.infocrm.site;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SiteService {
    private final SiteRepository siteRepository;

    public List<Site> getAll() {
        return siteRepository.findAll();
    }
}
