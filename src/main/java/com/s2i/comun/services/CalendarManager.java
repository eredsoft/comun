package com.s2i.comun.services;

import com.s2i.comun.dtos.CalendarDto;

import java.util.List;

public interface CalendarManager {
    List<CalendarDto> getAll(Long langId);
    CalendarDto getById(Long id, Long langId);
    CalendarDto save(CalendarDto calendarDto, Long langId);
    CalendarDto addOrReplaceLang(CalendarDto calendarDto, Long langId);
    void delete(Long id);
}
