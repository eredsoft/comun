package com.s2i.comun.services;

import com.s2i.comun.config.audit.AuthService;
import com.s2i.comun.dtos.TaxTypesDto;
import com.s2i.comun.entities.TaxTypes;
import com.s2i.comun.entities.TaxTypesLang;
import com.s2i.comun.entities.TaxTypesLangPk;
import com.s2i.comun.entities.VwTaxTypesPk;
import com.s2i.comun.repositories.TaxTypesLangRepository;
import com.s2i.comun.repositories.TaxTypesRepository;
import com.s2i.comun.repositories.VwTaxTypesRepository;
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
public class TaxTypesManagerImpl implements TaxTypesManager {
    private final TaxTypesRepository taxTypesRepository;
    private final TaxTypesLangRepository taxTypesLangRepository;
    private final VwTaxTypesRepository vwTaxTypesRepository;
    private final ConversionService conversionService;
    private final AuthService authService;

    @Override
    @Transactional(readOnly = true)
    public List<TaxTypesDto> getAll(Long langId) {
        return conversionService.convertListToDto(vwTaxTypesRepository.findAllByLangId(langId), TaxTypesDto.class);
    }

    @Override
    @Transactional(readOnly = true)
    public TaxTypesDto getById(Long id, Long langId) {
        final var entity = vwTaxTypesRepository.findById(new VwTaxTypesPk(id, langId))
                .orElseThrow(() -> new RuntimeException("TaxTypes no found for id: " + id));
        return conversionService.convertToDto(entity, TaxTypesDto.class);
    }

    @Override
    public TaxTypesDto save(TaxTypesDto taxTypesDto, Long langId) {
        if (taxTypesDto == null) return null;
        final var taxTypessaved = taxTypesRepository.saveAndFlush(conversionService.convertToEntity(taxTypesDto, TaxTypes.class));
        taxTypesDto.setId(taxTypessaved.getId());
        saveOrUpdateLang(taxTypesDto, langId);
        return getById(taxTypesDto.getId(), taxTypesDto.getLangId());
    }

    @Override
    public TaxTypesDto addOrReplaceLang(TaxTypesDto taxTypesDto, Long langId) {
        if (taxTypesDto == null) return null;
        saveOrUpdateLang(taxTypesDto, langId);
        return getById(taxTypesDto.getId(), taxTypesDto.getLangId());
    }

    private TaxTypesLang saveOrUpdateLang(TaxTypesDto taxTypesDto, Long langId) {
        if (taxTypesDto == null) return null;
        if (taxTypesDto.getLangId() == null) taxTypesDto.setLangId(langId);
        final var entity = taxTypesLangRepository
                .findById(new TaxTypesLangPk(taxTypesDto.getId(), taxTypesDto.getLangId()))
                .map(lang -> {
                    lang.setName(taxTypesDto.getName());
                    return lang;
                })
                .orElseGet(() -> conversionService.convertToEntity(taxTypesDto, TaxTypesLang.class));
        return taxTypesLangRepository.saveAndFlush(entity);
    }

    @Override
    public void delete(Long id) {
        taxTypesRepository.findById(id).ifPresent(taxTypes -> {
            taxTypes.setDeleteOn(Instant.now());
            taxTypes.setDeleteBy(authService.getPrincipalSub());
            taxTypesRepository.save(taxTypes);
        });
    }

}
