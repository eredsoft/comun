package com.s2i.comun.repositories;

import com.s2i.comun.entities.MaritalStatusLang;
import com.s2i.comun.entities.MaritalStatusLangPk;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MaritalStatusLangRepository extends JpaRepository<MaritalStatusLang, MaritalStatusLangPk> {
}
