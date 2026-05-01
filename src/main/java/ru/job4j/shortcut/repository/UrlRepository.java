package ru.job4j.shortcut.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import ru.job4j.shortcut.model.Site;
import ru.job4j.shortcut.model.Url;

import java.util.List;
import java.util.Optional;

@Repository
public interface UrlRepository extends JpaRepository<Url, Long> {

    List<Url> findAllBySite(Site site);

    Optional<Url> findByCode(String code);

    Optional<Url> findByUrlAndSite(String url, Site site);

    @Modifying
    @Transactional
    @Query("update Url u set u.total = u.total + 1 where u.code = :code")
    void incrementTotalByCode(@Param("code") String code);
}

