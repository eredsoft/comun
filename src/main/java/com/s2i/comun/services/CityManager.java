package com.s2i.comun.services;

import com.s2i.comun.dtos.CityDto;

import java.util.List;

public interface CityManager {
    List<CityDto> getAll(Long langId);
    List<CityDto> getAllByProvince(Long provinceId, Long langId);
    CityDto getById(Long id, Long langId);
    CityDto save(CityDto cityDto, Long langId);
    CityDto addOrReplaceLang(CityDto cityDto, Long langId);
    CityDto updateCity(CityDto cityDto, Long langId) throws Exception;
    void delete(Long id);
}
