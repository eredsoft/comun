package com.s2i.comun.repositories;

import com.s2i.comun.entities.HolidayType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HolidayTypeRepository extends JpaRepository<HolidayType, Long> {
}
