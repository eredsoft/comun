package com.s2i.comun.repositories;

import com.s2i.comun.entities.CalendarsDetail;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CalendarsDetailRepository extends JpaRepository<CalendarsDetail, Long> {

    List<CalendarsDetail> findAllByCalendarIdAndYear(Long calendarId, Integer year);
}
