package com.s2i.comun.services;

import com.s2i.comun.dtos.LanguageDto;

import java.util.List;

public interface LanguageManager {
    List<LanguageDto> getAll(Long langId);
    LanguageDto getLanguageByLocale(String locale, Long langId);
    Long getLangIdFromLocale(String locale);
    LanguageDto getById(Long id, Long langId);
    LanguageDto save(LanguageDto languageDto, Long langId);
    LanguageDto addOrReplaceLang(LanguageDto languageDto, Long langId);
    LanguageDto updateLanguage(LanguageDto languageDto, Long langId) throws Exception;
    void delete(Long id) throws Exception;
}
