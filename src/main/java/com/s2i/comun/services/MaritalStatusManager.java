package com.s2i.comun.services;

import com.s2i.comun.dtos.MaritalStatusDto;

import java.util.List;

public interface MaritalStatusManager {
    List<MaritalStatusDto> getAll(Long langId);
    MaritalStatusDto getById(Long id, Long langId);
    MaritalStatusDto save(MaritalStatusDto maritalStatusDto, Long langId);
    MaritalStatusDto addOrReplaceLang(MaritalStatusDto maritalStatusDto, Long langId);
    void delete(Long id);
}
