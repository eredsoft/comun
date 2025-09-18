package com.s2i.comun.services;

import com.s2i.comun.config.audit.AuthService;
import com.s2i.comun.dtos.CityDto;
import com.s2i.comun.entities.CitiesLang;
import com.s2i.comun.entities.CitiesLangPk;
import com.s2i.comun.entities.City;
import com.s2i.comun.entities.VwCityPk;
import com.s2i.comun.repositories.CitiesLangRepository;
import com.s2i.comun.repositories.CityRepository;
import com.s2i.comun.repositories.VwCityRepository;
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
public class CityManagerImpl implements CityManager {

    private final CityRepository cityRepository;
    private final CitiesLangRepository citiesLangRepository;
    private final VwCityRepository vwCityRepository;
    private final ConversionService conversionService;
    private final AuthService authService;

    @Override
    @Transactional(readOnly = true)
    public List<CityDto> getAll(Long langId) {
        return conversionService.convertListToDto(vwCityRepository.findAllByLangId(langId), CityDto.class);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CityDto> getAllByProvince(Long provinceId, Long langId) {
        return conversionService.convertListToDto(vwCityRepository.findAllByProvinceIdAndLangId(provinceId, langId), CityDto.class);
    }

    @Override
    @Transactional(readOnly = true)
    public CityDto getById(Long id, Long langId) {
        final var entity = vwCityRepository.findById(new VwCityPk(id, langId))
                .orElseThrow(() -> new RuntimeException("City not found for id: " + id));
        return conversionService.convertToDto(entity, CityDto.class);
    }

    @Override
    public CityDto save(CityDto cityDto, Long langId) {
        if (cityDto == null) return null;
        final var citySaved = cityRepository.saveAndFlush(conversionService.convertToEntity(cityDto, City.class));
        cityDto.setId(citySaved.getId());
        saveOrUpdateLang(cityDto, langId);
        return getById(cityDto.getId(), cityDto.getLangId());
    }

    @Override
    public CityDto addOrReplaceLang(CityDto cityDto, Long langId) {
        if (cityDto == null) return null;
        saveOrUpdateLang(cityDto, langId);
        return getById(cityDto.getId(), cityDto.getLangId());
    }

    private CitiesLang saveOrUpdateLang(CityDto cityDto, Long langId) {
        if (cityDto == null) return null;
        if (cityDto.getLangId() == null) cityDto.setLangId(langId);
        final CitiesLang entity = citiesLangRepository
                .findById(new CitiesLangPk(cityDto.getId(), cityDto.getLangId()))
                .map(lang -> {
                    lang.setDescription(cityDto.getDescription());
                    return lang;
                } )
                .orElseGet(() -> conversionService.convertToEntity(cityDto, CitiesLang.class));
        return citiesLangRepository.saveAndFlush(entity);
    }

    @Override
    public CityDto updateCity(CityDto cityDto, Long langId) throws Exception {
        if (cityDto == null) return null;
        final var cityById = cityRepository.findById(cityDto.getId())
                .orElseThrow(() -> new Exception("City not found for id: " + cityDto.getId()));
        setUpdatableFields(cityById, cityDto);
        cityRepository.save(cityById);
        saveOrUpdateLang(cityDto, langId);
        return getById(cityDto.getId(), cityDto.getLangId());
    }

    private void setUpdatableFields(City cityById, CityDto cityDto) {
        if (cityDto.getCode() !=null) cityById.setCode(cityDto.getCode());
        if (cityDto.getProvinceId() != null) cityById.setProvinceId(cityDto.getProvinceId());
    }

    @Override
    public void delete(Long id) {
        cityRepository.findById(id).ifPresent(city -> {
            city.setDeleteOn(Instant.now());
            city.setDeleteBy(authService.getPrincipalSub());
            cityRepository.save(city);
        });
    }

}
