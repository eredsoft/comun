package com.s2i.comun.repositories;

import com.s2i.comun.entities.LanguageLang;
import com.s2i.comun.entities.LanguageLangPk;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LanguageLangRepository extends JpaRepository<LanguageLang, LanguageLangPk> {
}
