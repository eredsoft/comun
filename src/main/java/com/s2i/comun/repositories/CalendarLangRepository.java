package com.s2i.comun.repositories;

import com.s2i.comun.entities.CalendarsLang;
import com.s2i.comun.entities.CalendarsLangPk;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CalendarLangRepository extends JpaRepository<CalendarsLang, CalendarsLangPk> {
}
