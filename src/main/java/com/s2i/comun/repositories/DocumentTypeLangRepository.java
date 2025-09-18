package com.s2i.comun.repositories;

import com.s2i.comun.entities.DocumentTypesLang;
import com.s2i.comun.entities.DocumentTypesLangPk;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DocumentTypeLangRepository extends JpaRepository<DocumentTypesLang, DocumentTypesLangPk> {
}
