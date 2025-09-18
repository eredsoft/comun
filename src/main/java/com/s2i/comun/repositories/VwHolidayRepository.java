package com.s2i.comun.repositories;

import com.s2i.comun.entities.VwHoliday;
import com.s2i.comun.entities.VwHolidayPk;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VwHolidayRepository extends JpaRepository<VwHoliday, VwHolidayPk> {
    List<VwHoliday> findByLangId(Long langId);
    List<VwHoliday> findByHolidayTypeIdAndLangId(Long holidayTypeId, Long langId);
}
