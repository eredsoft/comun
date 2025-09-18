package com.s2i.comun.services;

import com.s2i.comun.dtos.HolidayDto;

import java.util.List;

public interface HolidayManager {
    List<HolidayDto> getAll(Long langId);
    List<HolidayDto> getAllByHolidayType(Long holidayTypeId, Long langId);
    HolidayDto getById(Long id, Long langId);
    HolidayDto save(HolidayDto holidayDto, Long langId);
    HolidayDto addOrReplaceLang(HolidayDto holidayDto, Long langId);
    void delete(Long id);
    List<HolidayDto> getAllByCalendarId(Long calendarId, Long langId, Integer year);
}
