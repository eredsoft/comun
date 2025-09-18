package com.s2i.comun.services;

import com.s2i.comun.config.audit.AuthService;
import com.s2i.comun.dtos.ProvinceDto;
import com.s2i.comun.entities.Province;
import com.s2i.comun.entities.ProvincesLang;
import com.s2i.comun.entities.ProvincesLangPk;
import com.s2i.comun.entities.VwProvincePk;
import com.s2i.comun.repositories.ProvinceRepository;
import com.s2i.comun.repositories.ProvincesLangRepository;
import com.s2i.comun.repositories.VwProvinceRepository;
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
public class ProvinceManagerImpl implements ProvinceManager {
    private final ProvinceRepository provinceRepository;
    private final ProvincesLangRepository provincesLangRepository;
    private final VwProvinceRepository vwProvinceRepository;
    private final ConversionService conversionService;
    private final AuthService authService;

    @Override
    @Transactional(readOnly = true)
    public List<ProvinceDto> getAll(Long langId) {
        return conversionService.convertListToDto(vwProvinceRepository.findAllByLangId(langId), ProvinceDto.class);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProvinceDto> getAllByCommunity(Long communityId, Long langId) {
        return conversionService.convertListToDto(vwProvinceRepository.findAllByCommunityIdAndLangId(communityId, langId), ProvinceDto.class);
    }

    @Transactional(readOnly = true)
    @Override
    public ProvinceDto getById(Long id, Long langId) {
        final var entity = vwProvinceRepository.findById(new VwProvincePk(id, langId))
                .orElseThrow(() -> new RuntimeException("Province not found for id: " + id));
        return conversionService.convertToDto(entity, ProvinceDto.class);
    }

    @Override
    public ProvinceDto save(ProvinceDto provinceDto, Long langId) {
        if (provinceDto == null) return null;
        final var provinceSaved = provinceRepository.saveAndFlush(conversionService.convertToEntity(provinceDto, Province.class));
        provinceDto.setId(provinceSaved.getId());
        saveOrUpdateLang(provinceDto, langId);
        return getById(provinceDto.getId(), provinceDto.getLangId());
    }

    @Override
    public ProvinceDto addOrReplaceLang(ProvinceDto provinceDto, Long langId) {
        if (provinceDto == null) return null;
        saveOrUpdateLang(provinceDto, langId);
        return getById(provinceDto.getId(), provinceDto.getLangId());
    }

    private ProvincesLang saveOrUpdateLang(ProvinceDto provinceDto, Long langId) {
        if (provinceDto == null) return null;
        if (provinceDto.getLangId() == null) provinceDto.setLangId(langId);

        final var entity = provincesLangRepository
                .findById(new ProvincesLangPk(provinceDto.getId(), provinceDto.getLangId()))
                .map(lang -> {
                    lang.setDescription(provinceDto.getDescription());
                    return lang;
                })
                .orElseGet(() -> conversionService.convertToEntity(provinceDto, ProvincesLang.class));
        return provincesLangRepository.saveAndFlush(entity);
    }

    @Override
    public ProvinceDto updateProvince(ProvinceDto provinceDto, Long langId) {
        if (provinceDto == null) return null;
        final var provinceGyId = provinceRepository.findById(provinceDto.getId())
                .orElseThrow(() -> new RuntimeException("Province not found for id: " + provinceDto.getId()));
        setUpdatableFields(provinceGyId, provinceDto);
        provinceRepository.save(provinceGyId);
        saveOrUpdateLang(provinceDto, langId);
        return getById(provinceDto.getId(), provinceDto.getLangId());
    }

    private void setUpdatableFields(Province provinceGyId, ProvinceDto provinceDto) {
        if (provinceDto.getCode() != null) provinceGyId.setCode(provinceDto.getCode());
        if (provinceDto.getCommunityId() != null) provinceGyId.setCommunityId(provinceDto.getCommunityId());
    }

    @Override
    public void delete(Long id) {
        provinceRepository.findById(id)
                .ifPresent(province -> {
                    province.setDeleteOn(Instant.now());
                    province.setDeleteBy(authService.getPrincipalSub());
                    provinceRepository.save(province);
                });
    }

}
