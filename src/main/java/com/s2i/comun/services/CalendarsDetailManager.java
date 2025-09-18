package com.s2i.comun.services;

import com.s2i.comun.dtos.CalendarDetailDto;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface CalendarsDetailManager {
    @Transactional(readOnly = true)
    List<CalendarDetailDto> getAll(Long langId);

    @Transactional(readOnly = true)
    List<CalendarDetailDto> getAllByCalendar(Long calendarId, Long langId);

    @Transactional(readOnly = true)
    CalendarDetailDto getById(Long id, Long langId);

    CalendarDetailDto save(CalendarDetailDto calendarDetailDto, Long langId);

    void delete(Long id);
}
