package com.s2i.comun.services;

import com.s2i.comun.config.audit.AuthService;
import com.s2i.comun.dtos.CalendarDetailDto;
import com.s2i.comun.entities.CalendarsDetail;
import com.s2i.comun.entities.VwCalendarDetailPk;
import com.s2i.comun.repositories.CalendarsDetailRepository;
import com.s2i.comun.repositories.VwCalendarDetailRepository;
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
public class CalendarsDetailManagerImpl implements CalendarsDetailManager {
    private final CalendarsDetailRepository calendarsDetailRepository;
    private final VwCalendarDetailRepository vwCalendarDetailRepository;
    private final ConversionService conversionService;
    private final AuthService authService;

    @Override
    @Transactional(readOnly = true)
    public List<CalendarDetailDto> getAll(Long langId) {
        return conversionService.convertListToDto(vwCalendarDetailRepository.findByLangId(langId), CalendarDetailDto.class);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CalendarDetailDto> getAllByCalendar(Long calendarId, Long langId) {
        return conversionService.convertListToDto(vwCalendarDetailRepository.findByCalendarIdAndLangId(calendarId, langId), CalendarDetailDto.class);
    }

    @Override
    @Transactional(readOnly = true)
    public CalendarDetailDto getById(Long id, Long langId) {
        final var entity = vwCalendarDetailRepository.findById(new VwCalendarDetailPk(id, langId))
                .orElseThrow(() -> new RuntimeException("CalendarDetail not found for id: " + id));
        return conversionService.convertToDto(entity, CalendarDetailDto.class);
    }

    @Override
    public CalendarDetailDto save(CalendarDetailDto calendarDetailDto, Long langId) {
        if (calendarDetailDto == null) return null;
        final var calendarDetailSaved = calendarsDetailRepository.saveAndFlush(conversionService.convertToEntity(calendarDetailDto, CalendarsDetail.class));
        calendarDetailDto.setId(calendarDetailSaved.getId());
        return getById(calendarDetailSaved.getId(), calendarDetailDto.getLangId() != null ? calendarDetailDto.getLangId() : langId);
    }

    @Override
    public void delete(Long id) {
        calendarsDetailRepository.findById(id)
                .ifPresent(calendarsDetail -> {
                    calendarsDetail.setDeleteOn(Instant.now());
                    calendarsDetail.setDeleteBy(authService.getPrincipalSub());
                    calendarsDetailRepository.save(calendarsDetail);
                });
    }
}
