package com.s2i.comun.services;

import com.s2i.comun.config.audit.AuthService;
import com.s2i.comun.dtos.CountryDto;
import com.s2i.comun.entities.CountriesLang;
import com.s2i.comun.entities.CountriesLangPk;
import com.s2i.comun.entities.Country;
import com.s2i.comun.entities.VwCountryPk;
import com.s2i.comun.repositories.CountriesLangRepository;
import com.s2i.comun.repositories.CountryRepository;
import com.s2i.comun.repositories.VwCountryRepository;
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
public class CountryManagerImpl implements CountryManager {
    private final CountryRepository countryRepository;
    private final CountriesLangRepository countriesLangRepository;
    private final VwCountryRepository vwCountryRepository;
    private final ConversionService conversionService;
    private final AuthService authService;

    @Override
    @Transactional(readOnly = true)
    public List<CountryDto> getAll(Long langId) {
        return conversionService.convertListToDto(vwCountryRepository.findAllByLangId(langId), CountryDto.class);
    }

    @Override
    @Transactional(readOnly = true)
    public CountryDto getById(Long id, Long langId) {
        final var result = vwCountryRepository.findById(new VwCountryPk(id, langId))
                .orElseThrow(() -> new RuntimeException("Country not found for id: " + id));
        return conversionService.convertToDto(result, CountryDto.class);
    }

    @Override
    public CountryDto save(CountryDto countryDto, Long langId) {
        if (countryDto == null) return null;
        final var countrySaved = countryRepository.saveAndFlush(conversionService.convertToEntity(countryDto, Country.class));
        countryDto.setId(countrySaved.getId());
        CountriesLang cl = saveOrUpdateLang(countryDto, langId);
        return getById(countryDto.getId(), countryDto.getLangId());
    }

    @Override
    public CountryDto addOrReplaceLang(CountryDto countryDto, Long langId) {
        if (countryDto == null) return null;
        saveOrUpdateLang(countryDto, langId);
        return getById(countryDto.getId(), countryDto.getLangId());
    }

    private CountriesLang saveOrUpdateLang(CountryDto countryDto, Long langId) {
        if (countryDto == null) return null;
        if (countryDto.getLangId() == null) countryDto.setLangId(langId);
        final CountriesLang entity = countriesLangRepository
            .findById(new CountriesLangPk(countryDto.getId(), countryDto.getLangId()))
            .map(lang -> {
                lang.setDescription(countryDto.getDescription());
                return lang;
            } )
            .orElseGet(() -> conversionService.convertToEntity(countryDto, CountriesLang.class));
        return countriesLangRepository.saveAndFlush(entity);
    }

    @Override
    public CountryDto updateCountry(CountryDto countryDto, Long langId) throws Exception {
        if (countryDto == null) return null;
        final var countryById = countryRepository.findById(countryDto.getId())
                .orElseThrow(() -> new Exception("Country not found for id: " + countryDto.getId()));
        setUpdatableFields(countryById, countryDto);
        countryRepository.saveAndFlush(countryById);
        saveOrUpdateLang(countryDto, langId);
        return getById(countryDto.getId(), countryDto.getLangId());
    }

    private void setUpdatableFields(Country country, CountryDto countryDto) {
        if (countryDto.getAlpha2() != null) country.setAlpha2(countryDto.getAlpha2());
        if (countryDto.getAlpha3() != null) country.setAlpha3(countryDto.getAlpha3());
        if (countryDto.getIsoCode() != null) country.setIsoCode(countryDto.getIsoCode());
    }

    @Override
    public void delete(Long id) {
        countryRepository.findById(id).ifPresent(country -> {
            country.setDeleteOn(Instant.now());
            country.setDeleteBy(authService.getPrincipalSub());
            countryRepository.saveAndFlush(country);
        });
    }

}
