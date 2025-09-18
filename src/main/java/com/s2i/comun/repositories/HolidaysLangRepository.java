package com.s2i.comun.repositories;

import com.s2i.comun.entities.HolidaysLang;
import com.s2i.comun.entities.HolidaysLangPk;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HolidaysLangRepository extends JpaRepository<HolidaysLang, HolidaysLangPk> {
}
