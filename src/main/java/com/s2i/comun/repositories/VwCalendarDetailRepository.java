package com.s2i.comun.repositories;

import com.s2i.comun.entities.VwCalendarDetail;
import com.s2i.comun.entities.VwCalendarDetailPk;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VwCalendarDetailRepository extends JpaRepository<VwCalendarDetail, VwCalendarDetailPk> {
    List<VwCalendarDetail> findByLangId(Long langId);
    List<VwCalendarDetail> findByCalendarIdAndLangId(Long calendarId, Long langId);
}
