package com.s2i.comun.repositories;

import com.s2i.comun.entities.CountriesLang;
import com.s2i.comun.entities.CountriesLangPk;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CountriesLangRepository extends JpaRepository<CountriesLang, CountriesLangPk> {
}
