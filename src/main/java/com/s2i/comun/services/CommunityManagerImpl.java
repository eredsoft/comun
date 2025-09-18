package com.s2i.comun.services;

import com.s2i.comun.config.audit.AuthService;
import com.s2i.comun.dtos.CommunityDto;
import com.s2i.comun.entities.CommunitiesLang;
import com.s2i.comun.entities.CommunitiesLangPk;
import com.s2i.comun.entities.Community;
import com.s2i.comun.entities.VwCommunityPk;
import com.s2i.comun.repositories.CommunityLangRepository;
import com.s2i.comun.repositories.CommunityRepository;
import com.s2i.comun.repositories.VwCommunityRepository;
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
public class CommunityManagerImpl implements CommunityManager {
    private final CommunityRepository communityRepository;
    private final CommunityLangRepository communityLangRepository;
    private final VwCommunityRepository vwCommunityRepository;
    private final ConversionService conversionService;
    private final AuthService authService;

    @Override
    @Transactional(readOnly = true)
    public List<CommunityDto> getAll(Long langId) {
        final var result = vwCommunityRepository.findAllByLangId(langId);
        return conversionService.convertListToDto(result, CommunityDto.class);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CommunityDto> getAllByCountry(Long countryId, Long langId) {
        final var result = vwCommunityRepository.findAllByCountryIdAndLangId(countryId, langId);
        return conversionService.convertListToDto(result, CommunityDto.class);
    }

    @Override
    @Transactional(readOnly = true)
    public CommunityDto getById(Long id, Long langId) {
        final var entity = vwCommunityRepository.findById(new VwCommunityPk(id, langId))
            .orElseThrow(() -> new RuntimeException("Community not found for id: " + id));
        return conversionService.convertToDto(entity, CommunityDto.class);
    }

    @Override
    public CommunityDto save(CommunityDto communityDto, Long langId) {
        if (communityDto == null) return null;
        final var communitySaved = communityRepository.saveAndFlush(conversionService.convertToEntity(communityDto, Community.class));
        communityDto.setId(communitySaved.getId());
        saveOrUpdateLang(communityDto, langId);
        return getById(communityDto.getId(), communityDto.getLangId());
    }

    @Override
    public CommunityDto addOrReplaceLang(CommunityDto communityDto, Long langId) {
        if (communityDto == null) return null;
        saveOrUpdateLang(communityDto, langId);
        return getById(communityDto.getId(), communityDto.getLangId());
    }

    private CommunitiesLang saveOrUpdateLang(CommunityDto communityDto, Long langId) {
        if (communityDto == null) return null;
        if (communityDto.getLangId() == null) communityDto.setLangId(langId);
        final var entity = communityLangRepository.findById(new CommunitiesLangPk(communityDto.getId(), communityDto.getLangId()))
                .map(lang -> {
                    lang.setDescription(communityDto.getDescription());
                    return lang;
                })
                .orElseGet(() -> conversionService.convertToEntity(communityDto, CommunitiesLang.class));
        return communityLangRepository.saveAndFlush(entity);
    }

    @Override
    public CommunityDto upadateCommunity(CommunityDto communityDto, Long langId) throws Exception {
        if (communityDto == null) return null;
        final var communityById = communityRepository.findById(communityDto.getId())
                .orElseThrow(() -> new Exception("Community not found for id: " + communityDto.getId()));
        setUpdatableFields(communityById, communityDto);
        communityRepository.save(communityById);
        saveOrUpdateLang(communityDto, langId);
        return getById(communityDto.getId(), communityDto.getLangId());
    }

    private void setUpdatableFields(Community entity, CommunityDto dto) {
        if (dto.getCode() != null) entity.setCode(dto.getCode());
        if (dto.getCountryId() != null) entity.setCountryId(dto.getCountryId());
    }

    @Override
    public void delete(Long id) throws Exception {
        communityRepository.findById(id).ifPresent(community -> {
            community.setDeleteOn(Instant.now());
            community.setDeleteBy(authService.getPrincipalSub());
            communityRepository.save(community);
        });
    }

}
