package com.s2i.comun.services;

import com.s2i.comun.config.audit.AuthService;
import com.s2i.comun.dtos.GenderDto;
import com.s2i.comun.entities.Gender;
import com.s2i.comun.entities.GenderLang;
import com.s2i.comun.entities.GenderLangPk;
import com.s2i.comun.entities.VwGenderPk;
import com.s2i.comun.repositories.GenderLangRepository;
import com.s2i.comun.repositories.GenderRepository;
import com.s2i.comun.repositories.VwGenderRepository;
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
public class GenderManagerImpl implements GenderManager {
    private final GenderRepository genderRepository;
    private final GenderLangRepository genderLangRepository;
    private final VwGenderRepository vwGenderRepository;
    private final ConversionService conversionService;
    private final AuthService authService;

    @Override
    @Transactional(readOnly = true)
    public List<GenderDto> getAll(Long langId) {
        return conversionService.convertListToDto(vwGenderRepository.findAllByLangId(langId), GenderDto.class);
    }

    @Override
    @Transactional(readOnly = true)
    public GenderDto getById(Long id, Long langId) {
        final var entity = vwGenderRepository.findById(new VwGenderPk(id, langId))
                .orElseThrow(() -> new RuntimeException("Gender no found for id: " + id));
        return conversionService.convertToDto(entity, GenderDto.class);
    }

    @Override
    public GenderDto save(GenderDto genderDto, Long langId) {
        if (genderDto == null) return null;
        final var gendersaved = genderRepository.saveAndFlush(conversionService.convertToEntity(genderDto, Gender.class));
        genderDto.setId(gendersaved.getId());
        saveOrUpdateLang(genderDto, langId);
        return getById(genderDto.getId(), genderDto.getLangId());
    }

    @Override
    public GenderDto addOrReplaceLang(GenderDto genderDto, Long langId) {
        if (genderDto == null) return null;
        saveOrUpdateLang(genderDto, langId);
        return getById(genderDto.getId(), genderDto.getLangId());
    }

    private GenderLang saveOrUpdateLang(GenderDto genderDto, Long langId) {
        if (genderDto == null) return null;
        if (genderDto.getLangId() == null) genderDto.setLangId(langId);
        final var entity = genderLangRepository
                .findById(new GenderLangPk(genderDto.getId(), genderDto.getLangId()))
                .map(lang -> {
                    lang.setDescription(genderDto.getDescription());
                    return lang;
                })
                .orElseGet(() -> conversionService.convertToEntity(genderDto, GenderLang.class));
        return genderLangRepository.saveAndFlush(entity);
    }

    @Override
    public void delete(Long id) {
        genderRepository.findById(id).ifPresent(gender -> {
            gender.setDeleteOn(Instant.now());
            gender.setDeleteBy(authService.getPrincipalSub());
            genderRepository.save(gender);
        });
    }

}
