package com.s2i.comun.services;

import com.s2i.comun.dtos.TaxTypesDto;

import java.util.List;

public interface TaxTypesManager {
    List<TaxTypesDto> getAll(Long langId);
    TaxTypesDto getById(Long id, Long langId);
    TaxTypesDto save(TaxTypesDto taxTypesDto, Long langId);
    TaxTypesDto addOrReplaceLang(TaxTypesDto taxTypesDto, Long langId);
    void delete(Long id);
}
