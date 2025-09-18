package com.s2i.comun.services;

import com.s2i.comun.config.audit.AuthService;
import com.s2i.comun.dtos.CurrencyDto;
import com.s2i.comun.entities.CurrenciesLang;
import com.s2i.comun.entities.CurrenciesLangPk;
import com.s2i.comun.entities.Currency;
import com.s2i.comun.entities.VwCurrencyPk;
import com.s2i.comun.repositories.CurrenciesLangRepository;
import com.s2i.comun.repositories.CurrencyRepository;
import com.s2i.comun.repositories.VwCurrencyRepository;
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
public class CurrencyManagerImpl implements CurrencyManager {
    private final CurrencyRepository currencyRepository;
    private final CurrenciesLangRepository currenciesLangRepository;
    private final VwCurrencyRepository vwCurrencyRepository;
    private final ConversionService conversionService;
    private final AuthService authService;

    @Override
    @Transactional(readOnly = true)
    public List<CurrencyDto> getAll(Long langId) {
        return conversionService.convertListToDto(vwCurrencyRepository.findAllByLangId(langId), CurrencyDto.class);
    }

    @Override
    @Transactional(readOnly = true)
    public CurrencyDto getById(Long id, Long langId) {
        final var result = vwCurrencyRepository.findById(new VwCurrencyPk(id, langId))
                .orElseThrow(() -> new RuntimeException("Currency not found for id: " + id));
        return conversionService.convertToDto(result, CurrencyDto.class);
    }

    @Override
    public CurrencyDto save(CurrencyDto currencyDto, Long langId) {
        if (currencyDto == null) return null;
        final var currencySaved = currencyRepository.saveAndFlush(conversionService.convertToEntity(currencyDto, Currency.class));
        currencyDto.setId(currencySaved.getId());
        CurrenciesLang cl = saveOrUpdateLang(currencyDto, langId);
        return getById(currencyDto.getId(), currencyDto.getLangId());
    }

    @Override
    public CurrencyDto addOrReplaceLang(CurrencyDto currencyDto, Long langId) {
        if (currencyDto == null) return null;
        saveOrUpdateLang(currencyDto, langId);
        return getById(currencyDto.getId(), currencyDto.getLangId());
    }

    private CurrenciesLang saveOrUpdateLang(CurrencyDto currencyDto, Long langId) {
        if (currencyDto == null) return null;
        if (currencyDto.getLangId() == null) currencyDto.setLangId(langId);
        final CurrenciesLang entity = currenciesLangRepository
            .findById(new CurrenciesLangPk(currencyDto.getId(), currencyDto.getLangId()))
            .map(lang -> {
                lang.setDescription(currencyDto.getDescription());
                return lang;
            } )
            .orElseGet(() -> conversionService.convertToEntity(currencyDto, CurrenciesLang.class));
        return currenciesLangRepository.saveAndFlush(entity);
    }

    @Override
    public CurrencyDto updateCurrency(CurrencyDto currencyDto, Long langId) throws Exception {
        if (currencyDto == null) return null;
        final var currencyById = currencyRepository.findById(currencyDto.getId())
                .orElseThrow(() -> new Exception("Currency not found for id: " + currencyDto.getId()));
        setUpdatableFields(currencyById, currencyDto);
        currencyRepository.saveAndFlush(currencyById);
        saveOrUpdateLang(currencyDto, langId);
        return getById(currencyDto.getId(), currencyDto.getLangId());
    }

    private void setUpdatableFields(Currency currency, CurrencyDto currencyDto) {
        if (currencyDto.getSymbol() != null) currency.setSymbol(currencyDto.getSymbol());
        if (currencyDto.getCode() != null) currency.setCode(currencyDto.getCode());
    }

    @Override
    public void delete(Long id) {
        currencyRepository.findById(id).ifPresent(currency -> {
            currency.setDeleteOn(Instant.now());
            currency.setDeleteBy(authService.getPrincipalSub());
            currencyRepository.saveAndFlush(currency);
        });
    }

}
