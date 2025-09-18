package com.s2i.comun.services;

import com.s2i.comun.dtos.CommunityDto;

import java.util.List;

public interface CommunityManager {
    List<CommunityDto> getAll(Long langId);
    List<CommunityDto> getAllByCountry(Long countryId, Long langId);
    CommunityDto getById(Long id, Long langId);
    CommunityDto save(CommunityDto communityDto, Long langId);
    CommunityDto addOrReplaceLang(CommunityDto communityDto, Long langId);
    CommunityDto upadateCommunity(CommunityDto communityDto, Long langId) throws Exception;
    void delete(Long id) throws Exception;
}
