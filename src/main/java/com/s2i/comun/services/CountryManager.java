package com.s2i.comun.services;

import com.s2i.comun.dtos.CountryDto;

import java.util.List;

public interface CountryManager {
    List<CountryDto> getAll(Long langId);
    CountryDto getById(Long id, Long langId);
    CountryDto save(CountryDto countryDto, Long langId);
    CountryDto addOrReplaceLang(CountryDto countryDto, Long langId);
    CountryDto updateCountry(CountryDto countryDto, Long langId) throws Exception;
    void delete(Long id);
}
