package com.s2i.comun.repositories;

import com.s2i.comun.entities.VwLanguage;
import com.s2i.comun.entities.VwLanguagePk;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface VwLanguageRepository extends JpaRepository<VwLanguage, VwLanguagePk> {
    List<VwLanguage> findAllByLangId(Long langId);
    Optional<VwLanguage> findFirstByLocaleAndLangId(String locale, Long langId);
    Optional<VwLanguage> findFirstByLocale(String locale);
}
