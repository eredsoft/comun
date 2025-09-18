package com.s2i.comun.repositories;

import com.s2i.comun.entities.TaxTypesLang;
import com.s2i.comun.entities.TaxTypesLangPk;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaxTypesLangRepository extends JpaRepository<TaxTypesLang, TaxTypesLangPk> {
}
