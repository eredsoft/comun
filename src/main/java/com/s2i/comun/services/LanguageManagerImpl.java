package com.s2i.comun.services;

import com.s2i.comun.config.audit.AuthService;
import com.s2i.comun.dtos.LanguageDto;
import com.nundusoft.common.entities.*;
import com.s2i.comun.entities.*;
import com.s2i.comun.repositories.LanguageLangRepository;
import com.s2i.comun.repositories.LanguageRepository;
import com.s2i.comun.repositories.VwLanguageRepository;
import com.s2i.comun.utils.ConversionService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class LanguageManagerImpl implements LanguageManager {

    @Value("${default.langid: 1}")
    private Long defaultLangId;

    private final LanguageRepository languageRepository;
    private final LanguageLangRepository languageLangRepository;
    private final ConversionService conversionService;
    private final AuthService authService;
    private final VwLanguageRepository vwLanguageRepository;

    @Override
    @Transactional(readOnly = true)
    public List<LanguageDto> getAll(Long langId) {
        return conversionService.convertListToDto(
                vwLanguageRepository.findAllByLangId(langId), LanguageDto.class);
    }

    @Override
    @Transactional(readOnly = true)
    public LanguageDto getLanguageByLocale(String locale, Long langId) {
        final var vwLanguage = vwLanguageRepository.findFirstByLocaleAndLangId(locale, langId)
                .orElseThrow(() -> new RuntimeException("Language not found for locale: " + locale));
        return conversionService.convertToDto(vwLanguage, LanguageDto.class);
    }

    @Override
    @Transactional(readOnly = true)
    public Long getLangIdFromLocale(String locale) {
        return vwLanguageRepository.findFirstByLocale(locale)
                .map(VwLanguage::getId)
                .orElse(defaultLangId);
    }

    @Override
    @Transactional(readOnly = true)
    public LanguageDto getById(Long id, Long langId) {
        final var vwLanguage = vwLanguageRepository.findById(new VwLanguagePk(id, langId))
                .orElseThrow(() -> new RuntimeException("Language not found for id: " + id));
        return conversionService.convertToDto(vwLanguage, LanguageDto.class);
    }

    @Override
    public LanguageDto save(LanguageDto languageDto, Long langId) {
        if (languageDto == null) return null;
        final var languageSaved = languageRepository.saveAndFlush(
                conversionService.convertToEntity(languageDto, Language.class));
        languageDto.setId(languageSaved.getId());
        saveOrUpadateLang(languageDto, langId);

        return getById(languageSaved.getId(), languageDto.getLangId());
    }

    @Override
    public LanguageDto addOrReplaceLang(LanguageDto languageDto, Long langId) {
        if (languageDto == null) return null;
        saveOrUpadateLang(languageDto, langId);
        return languageDto;
    }

    private LanguageLang saveOrUpadateLang(LanguageDto languageDto, Long langId) {
        if (languageDto == null) return null;
        if (languageDto.getLangId() == null) languageDto.setLangId(langId);
        final LanguageLang entity = languageLangRepository
                .findById(new LanguageLangPk(languageDto.getId(), languageDto.getLangId()))
                .map(lang -> {
                    lang.setDescription(languageDto.getDescription());
                    return lang;
                })
                .orElseGet(() -> conversionService.convertToEntity(languageDto, LanguageLang.class));
        return languageLangRepository.saveAndFlush(entity);
    }

    @Override
    public LanguageDto updateLanguage(LanguageDto languageDto, Long langId) throws Exception {
        if (languageDto == null) return null;
        final var languageById = languageRepository.findById(languageDto.getId())
                .orElseThrow(() -> new Exception("Language not found for id: " + languageDto.getId()));
        setUpdatableFields(languageById, languageDto);
        languageRepository.save(languageById);
        saveOrUpadateLang(languageDto, langId);
        return languageDto;
    }

    private void setUpdatableFields(Language language, LanguageDto languageDto) {
        if (languageDto.getCode() != null) language.setCode(languageDto.getCode());
        if (languageDto.getLocale() != null) language.setLocale(languageDto.getLocale());
    }

    @Override
    public void delete(Long id) throws Exception {
        languageRepository.findById(id).ifPresent(language -> {
            language.setDeleteOn(LocalDate.now());
            language.setDeleteBy(authService.getPrincipalSub());
            languageRepository.save(language);
        });
    }

}
