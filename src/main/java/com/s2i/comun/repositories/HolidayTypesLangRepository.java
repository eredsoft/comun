package com.s2i.comun.repositories;

import com.s2i.comun.entities.HolidayTypesLang;
import com.s2i.comun.entities.HolidayTypesLangPk;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HolidayTypesLangRepository extends JpaRepository<HolidayTypesLang, HolidayTypesLangPk> {
}
