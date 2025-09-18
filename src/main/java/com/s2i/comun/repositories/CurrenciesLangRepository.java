package com.s2i.comun.repositories;

import com.s2i.comun.entities.CurrenciesLang;
import com.s2i.comun.entities.CurrenciesLangPk;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CurrenciesLangRepository extends JpaRepository<CurrenciesLang, CurrenciesLangPk> {
}
