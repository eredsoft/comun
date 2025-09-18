package com.s2i.comun.services;

import com.s2i.comun.config.audit.AuthService;
import com.s2i.comun.dtos.HolidayDto;
import com.nundusoft.common.entities.*;
import com.s2i.comun.entities.*;
import com.s2i.comun.repositories.CalendarsDetailRepository;
import com.s2i.comun.repositories.HolidayRepository;
import com.s2i.comun.repositories.HolidaysLangRepository;
import com.s2i.comun.repositories.VwHolidayRepository;
import com.s2i.comun.utils.ConversionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
@Transactional
public class HolidayManagerImpl implements HolidayManager {

    private final HolidayRepository holidayRepository;
    private final HolidaysLangRepository holidaysLangRepository;
    private final VwHolidayRepository vwHolidayRepository;
    private final ConversionService conversionService;
    private final CalendarsDetailRepository calendarsDetailRepository;
    private final AuthService authService;

    @Override
    @Transactional(readOnly = true)
    public List<HolidayDto> getAll(Long langId) {
        return conversionService.convertListToDto(vwHolidayRepository.findByLangId(langId), HolidayDto.class);
    }

    @Override
    @Transactional(readOnly = true)
    public List<HolidayDto> getAllByHolidayType(Long holidayTypeId, Long langId) {
        return conversionService.convertListToDto(vwHolidayRepository.findByHolidayTypeIdAndLangId(holidayTypeId, langId), HolidayDto.class);
    }

    @Override
    @Transactional(readOnly = true)
    public HolidayDto getById(Long id, Long langId) {
        final var entity = vwHolidayRepository.findById(new VwHolidayPk(id, langId))
                .orElseThrow(() -> new RuntimeException("Holiday not found for id: " + id));
        return conversionService.convertToDto(entity, HolidayDto.class);
    }

    @Override
    public HolidayDto save(HolidayDto holidayDto, Long langId) {
        if (holidayDto == null) return null;
        final var holidaySaved = holidayRepository.saveAndFlush(conversionService.convertToEntity(holidayDto, Holiday.class));
        holidayDto.setId(holidaySaved.getId());
        saveOrUpdateLang(holidayDto, langId);
        return getById(holidayDto.getId(), holidayDto.getLangId());
    }

    @Override
    public HolidayDto addOrReplaceLang(HolidayDto holidayDto, Long langId) {
        if (holidayDto == null) return null;
        saveOrUpdateLang(holidayDto, langId);
        return getById(holidayDto.getId(), holidayDto.getLangId());
    }

    private HolidaysLang saveOrUpdateLang(HolidayDto holidayDto, Long langId) {
        if (holidayDto == null) return null;
        if (holidayDto.getLangId() == null) holidayDto.setLangId(langId);
        final HolidaysLang entity = holidaysLangRepository
                .findById(new HolidaysLangPk(holidayDto.getId(), holidayDto.getLangId()))
                .map(lang -> {
                    lang.setDescription(holidayDto.getDescription());
                    return lang;
                })
                .orElseGet(() -> conversionService.convertToEntity(holidayDto, HolidaysLang.class));
        return holidaysLangRepository.saveAndFlush(entity);
    }

    @Override
    public void delete(Long id) {
        holidayRepository.findById(id).ifPresent(holiday -> {
            holiday.setDeleteOn(Instant.now());
            holiday.setDeleteBy(authService.getPrincipalSub());
            holidayRepository.save(holiday);
        });
    }

    @Override
    public List<HolidayDto> getAllByCalendarId(Long calendarId, Long langId, Integer year) {
        try{
            List<CalendarsDetail> lista = calendarsDetailRepository.findAllByCalendarIdAndYear(calendarId, year);
            List<HolidayDto> holidays = new ArrayList<>();
            for (CalendarsDetail item: lista) {
                HolidayDto festivo = getById(item.getHolidayId(), langId);
                holidays.add(festivo);
            }
            return holidays;
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return List.of();
        }

    }

}
