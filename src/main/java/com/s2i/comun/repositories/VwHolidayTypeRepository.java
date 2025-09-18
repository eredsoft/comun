package com.s2i.comun.repositories;

import com.s2i.comun.entities.VwHolidayType;
import com.s2i.comun.entities.VwHolidayTypePk;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VwHolidayTypeRepository extends JpaRepository<VwHolidayType, VwHolidayTypePk> {
    List<VwHolidayType> findAllByLangId(Long langId);
}
