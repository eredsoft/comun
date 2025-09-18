package com.s2i.comun.services;

import com.s2i.comun.dtos.CurrencyDto;

import java.util.List;

public interface CurrencyManager {
    List<CurrencyDto> getAll(Long langId);
    CurrencyDto getById(Long id, Long langId);
    CurrencyDto save(CurrencyDto currencyDto, Long langId);
    CurrencyDto addOrReplaceLang(CurrencyDto currencyDto, Long langId);
    CurrencyDto updateCurrency(CurrencyDto currencyDto, Long langId) throws Exception;
    void delete(Long id);
}
