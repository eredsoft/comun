package com.s2i.comun.services;

import com.s2i.comun.config.audit.AuthService;
import com.s2i.comun.dtos.MaritalStatusDto;
import com.s2i.comun.entities.MaritalStatus;
import com.s2i.comun.entities.MaritalStatusLang;
import com.s2i.comun.entities.MaritalStatusLangPk;
import com.s2i.comun.entities.VwMaritalStatusPk;
import com.s2i.comun.repositories.MaritalStatusLangRepository;
import com.s2i.comun.repositories.MaritalStatusRepository;
import com.s2i.comun.repositories.VwMaritalStatusRepository;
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
public class MaritalStatusManagerImpl implements MaritalStatusManager {
    private final MaritalStatusRepository maritalStatusRepository;
    private final MaritalStatusLangRepository maritalStatusLangRepository;
    private final VwMaritalStatusRepository vwMaritalStatusRepository;
    private final ConversionService conversionService;
    private final AuthService authService;

    @Override
    @Transactional(readOnly = true)
    public List<MaritalStatusDto> getAll(Long langId) {
        return conversionService.convertListToDto(vwMaritalStatusRepository.findAllByLangId(langId), MaritalStatusDto.class);
    }

    @Override
    @Transactional(readOnly = true)
    public MaritalStatusDto getById(Long id, Long langId) {
        final var entity = vwMaritalStatusRepository.findById(new VwMaritalStatusPk(id, langId))
                .orElseThrow(() -> new RuntimeException("Marital status not found for id: " + id));
        return conversionService.convertToDto(entity, MaritalStatusDto.class);
    }

    @Override
    public MaritalStatusDto save(MaritalStatusDto maritalStatusDto, Long langId) {
        if (maritalStatusDto == null) return null;
        final var maritalStatusSaved = maritalStatusRepository.saveAndFlush(conversionService.convertToEntity(maritalStatusDto, MaritalStatus.class));
        maritalStatusDto.setId(maritalStatusSaved.getId());
        saveOrUpdateLang(maritalStatusDto, langId);
        return getById(maritalStatusDto.getId(), maritalStatusDto.getLangId());
    }

    @Override
    public MaritalStatusDto addOrReplaceLang(MaritalStatusDto maritalStatusDto, Long langId) {
        if (maritalStatusDto == null) return null;
        saveOrUpdateLang(maritalStatusDto, langId);
        return getById(maritalStatusDto.getId(), maritalStatusDto.getLangId());
    }

    private MaritalStatusLang saveOrUpdateLang(MaritalStatusDto maritalStatusDto, Long langId) {
        if (maritalStatusDto == null) return null;
        if (maritalStatusDto.getLangId() == null) maritalStatusDto.setLangId(langId);
        final var entity = maritalStatusLangRepository
                .findById(new MaritalStatusLangPk(maritalStatusDto.getId(), maritalStatusDto.getLangId()))
                .map(lang -> {
                    lang.setDescription(maritalStatusDto.getDescription());
                    return lang;
                })
                .orElseGet(() -> conversionService.convertToEntity(maritalStatusDto, MaritalStatusLang.class));
        return maritalStatusLangRepository.saveAndFlush(entity);
    }

    @Override
    public void delete(Long id) {
        maritalStatusRepository.findById(id).ifPresent(maritalStatus -> {
            maritalStatus.setDeleteOn(Instant.now());
            maritalStatus.setDeleteBy(authService.getPrincipalSub());
            maritalStatusRepository.save(maritalStatus);
        });
    }
}
