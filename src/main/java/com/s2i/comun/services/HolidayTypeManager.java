package com.s2i.comun.services;

import com.s2i.comun.dtos.HolidayTypeDto;

import java.util.List;

public interface HolidayTypeManager {
    List<HolidayTypeDto> getAll(Long langId);
    HolidayTypeDto getById(Long id, Long langId);
    HolidayTypeDto save(HolidayTypeDto holidayTypeDto, Long langId);
    HolidayTypeDto addOrReplaceLang(HolidayTypeDto holidayTypeDto, Long langId);
    void delete(Long id);
}
