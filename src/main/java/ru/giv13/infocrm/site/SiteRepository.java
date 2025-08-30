package ru.giv13.infocrm.site;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SiteRepository extends JpaRepository<Site, Integer> {
    boolean existsByName(String name);

    boolean existsByLink(String link);
}
