package com.s2i.comun.repositories;

import com.s2i.comun.entities.GenderLang;
import com.s2i.comun.entities.GenderLangPk;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GenderLangRepository extends JpaRepository<GenderLang, GenderLangPk> {
}
