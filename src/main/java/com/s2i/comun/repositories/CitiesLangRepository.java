package com.s2i.comun.repositories;

import com.s2i.comun.entities.CitiesLang;
import com.s2i.comun.entities.CitiesLangPk;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CitiesLangRepository extends JpaRepository<CitiesLang, CitiesLangPk> {
}
