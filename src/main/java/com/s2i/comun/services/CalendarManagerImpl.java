package com.s2i.comun.services;

import com.s2i.comun.config.audit.AuthService;
import com.s2i.comun.dtos.CalendarDto;
import com.s2i.comun.entities.Calendar;
import com.s2i.comun.entities.CalendarsLang;
import com.s2i.comun.entities.CalendarsLangPk;
import com.s2i.comun.entities.VwCalendarPk;
import com.s2i.comun.repositories.CalendarLangRepository;
import com.s2i.comun.repositories.CalendarRepository;
import com.s2i.comun.repositories.VwCalendarRepository;
import com.s2i.comun.utils.ConversionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
@Transactional
public class CalendarManagerImpl implements CalendarManager {
    private final CalendarRepository calendarRepository;
    private final CalendarLangRepository calendarLangRepository;
    private final VwCalendarRepository vwCalendarRepository;
    private final ConversionService conversionService;
    private final AuthService authService;

    @Override
    @Transactional(readOnly = true)
    public List<CalendarDto> getAll(Long langId) {
        return conversionService.convertListToDto(vwCalendarRepository.findByLangId(langId), CalendarDto.class);
    }

    @Override
    @Transactional(readOnly = true)
    public CalendarDto getById(Long id, Long langId) {
        final var entity = vwCalendarRepository.findById(new VwCalendarPk(id, langId))
                .orElseThrow(() -> new RuntimeException("Calendar not found for id: " + id));
        return conversionService.convertToDto(entity, CalendarDto.class);
    }

    @Override
    public CalendarDto save(CalendarDto calendarDto, Long langId) {
        if (calendarDto == null) return null;
        final var calendarSaved = calendarRepository.saveAndFlush(conversionService.convertToEntity(calendarDto, Calendar.class));
        calendarDto.setId(calendarSaved.getId());
        saveOrUpdateLang(calendarDto, langId);
        return getById(calendarDto.getId(), calendarDto.getLangId());
    }

    @Override
    public CalendarDto addOrReplaceLang(CalendarDto calendarDto, Long langId) {
        if (calendarDto == null) return null;
        saveOrUpdateLang(calendarDto, langId);
        return getById(calendarDto.getId(), calendarDto.getLangId());
    }

    private CalendarsLang saveOrUpdateLang(CalendarDto calendarDto, Long langId) {
        if (calendarDto == null) return null;
        if (calendarDto.getLangId() == null) calendarDto.setLangId(langId);
        final CalendarsLang entity = calendarLangRepository
                .findById(new CalendarsLangPk(calendarDto.getId(), calendarDto.getLangId()))
                .map(lang -> {
                    lang.setDescription(calendarDto.getDescription());
                    return lang;
                })
                .orElseGet(() -> conversionService.convertToEntity(calendarDto, CalendarsLang.class));
        return calendarLangRepository.saveAndFlush(entity);
    }

    @Override
    public void delete(Long id) {
        calendarRepository.findById(id)
                .ifPresent(calendar -> {
                    calendar.setDeleteOn(Instant.now());
                    calendar.setDeleteBy(authService.getPrincipalSub());
                    calendarRepository.save(calendar);
                });
    }

}
