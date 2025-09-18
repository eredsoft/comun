package com.s2i.comun.services;

import com.s2i.comun.dtos.ProvinceDto;

import java.util.List;

public interface ProvinceManager {
    List<ProvinceDto> getAll(Long langId);
    List<ProvinceDto> getAllByCommunity(Long communityId, Long langId);
    ProvinceDto getById(Long id, Long langId);
    ProvinceDto save(ProvinceDto provinceDto, Long langId);
    ProvinceDto addOrReplaceLang(ProvinceDto provinceDto, Long langId);
    ProvinceDto updateProvince(ProvinceDto provinceDto, Long langId);
    void delete(Long id);
}
