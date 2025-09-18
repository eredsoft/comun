package com.s2i.comun.services;

import com.s2i.comun.dtos.GenderDto;

import java.util.List;

public interface GenderManager {
    List<GenderDto> getAll(Long langId);
    GenderDto getById(Long id, Long langId);
    GenderDto save(GenderDto genderDto, Long langId);
    GenderDto addOrReplaceLang(GenderDto genderDto, Long langId);
    void delete(Long id);
}
