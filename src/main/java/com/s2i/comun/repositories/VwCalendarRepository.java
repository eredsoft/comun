package com.s2i.comun.repositories;

import com.s2i.comun.entities.VwCalendar;
import com.s2i.comun.entities.VwCalendarPk;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VwCalendarRepository extends JpaRepository<VwCalendar, VwCalendarPk> {
    List<VwCalendar> findByLangId(Long langId);
}
