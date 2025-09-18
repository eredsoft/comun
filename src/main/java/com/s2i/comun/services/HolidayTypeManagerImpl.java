package com.s2i.comun.services;

import com.s2i.comun.config.audit.AuthService;
import com.s2i.comun.dtos.HolidayTypeDto;
import com.s2i.comun.entities.HolidayType;
import com.s2i.comun.entities.HolidayTypesLang;
import com.s2i.comun.entities.HolidayTypesLangPk;
import com.s2i.comun.entities.VwHolidayTypePk;
import com.s2i.comun.repositories.HolidayTypeRepository;
import com.s2i.comun.repositories.HolidayTypesLangRepository;
import com.s2i.comun.repositories.VwHolidayTypeRepository;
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
public class HolidayTypeManagerImpl implements HolidayTypeManager {
    private final HolidayTypeRepository holidayTypeRepository;
    private final HolidayTypesLangRepository holidayTypesLangRepository;
    private final VwHolidayTypeRepository vwHolidayTypeRepository;
    private final ConversionService conversionService;
    private final AuthService authService;

    @Override
    @Transactional(readOnly = true)
    public List<HolidayTypeDto> getAll(Long langId) {
        return conversionService.convertListToDto(vwHolidayTypeRepository.findAllByLangId(langId), HolidayTypeDto.class);
    }

    @Override
    @Transactional(readOnly = true)
    public HolidayTypeDto getById(Long id, Long langId) {
        final var entity = vwHolidayTypeRepository.findById(new VwHolidayTypePk(id, langId))
                .orElseThrow(() -> new RuntimeException("HolidayType not found for id: " + id));
        return conversionService.convertToDto(entity, HolidayTypeDto.class);
    }

    @Override
    public HolidayTypeDto save(HolidayTypeDto holidayTypeDto, Long langId) {
        if (holidayTypeDto == null) return null;
        final var holidayTypeSaved = holidayTypeRepository.saveAndFlush(conversionService.convertToEntity(holidayTypeDto, HolidayType.class));
        holidayTypeDto.setId(holidayTypeSaved.getId());
        saveOrUpdateLang(holidayTypeDto, langId);
        return getById(holidayTypeDto.getId(), holidayTypeDto.getLangId());
    }

    @Override
    public HolidayTypeDto addOrReplaceLang(HolidayTypeDto holidayTypeDto, Long langId) {
        if (holidayTypeDto == null) return null;
        saveOrUpdateLang(holidayTypeDto, langId);
        return getById(holidayTypeDto.getId(), holidayTypeDto.getLangId());
    }

    private HolidayTypesLang saveOrUpdateLang(HolidayTypeDto holidayTypeDto, Long langId) {
        if (holidayTypeDto == null) return null;
        if (holidayTypeDto.getLangId() == null) holidayTypeDto.setLangId(langId);
        final var entity = holidayTypesLangRepository
                .findById(new HolidayTypesLangPk(holidayTypeDto.getId(), holidayTypeDto.getLangId()))
                .map(lang -> {
                    lang.setDescription(holidayTypeDto.getDescription());
                    return lang;
                })
                .orElseGet(() -> conversionService.convertToEntity(holidayTypeDto, HolidayTypesLang.class));
        return holidayTypesLangRepository.saveAndFlush(entity);
    }

    @Override
    public void delete(Long id) {
        holidayTypeRepository.findById(id).ifPresent(holidayType -> {
            holidayType.setDeleteOn(Instant.now());
            holidayType.setDeleteBy(authService.getPrincipalSub());
            holidayTypeRepository.save(holidayType);
        });
    }

/*
    private List<HolidayTypeDto> mapToListDto(List<HolidayType> holidayTypes, Long langId) {
        return holidayTypes.stream()
                .map(holidayType -> mapToDto(holidayType, langId))
                .toList();
    }

    private HolidayTypeDto mapToDto(HolidayType holidayType, Long langId) {
        final var result = conversionService.convertToDto(holidayType, HolidayTypeDto.class);
        languageService.getLanguageSelected(holidayType.getHolidayTypesLangs(), langId)
                .ifPresent(lang -> {
                    result.setLangId(langId);
                    result.setDescription(lang.getDescription());
                });
        return result;
    }

    private HolidayType mapToEntity(HolidayTypeDto holidayTypeDto) {
        return conversionService.convertToEntity(holidayTypeDto, HolidayType.class);
    }*/

}
