package com.s2i.comun.services;

import com.s2i.comun.config.audit.AuthService;
import com.s2i.comun.dtos.PaymentMethodDto;
import com.s2i.comun.entities.PaymentMethod;
import com.s2i.comun.entities.PaymentMethodsLang;
import com.s2i.comun.entities.PaymentMethodsLangPk;
import com.s2i.comun.entities.VwPaymentMethodPk;
import com.s2i.comun.repositories.PaymentMethodLangRepository;
import com.s2i.comun.repositories.PaymentMethodRepository;
import com.s2i.comun.repositories.VwPaymentMethodRepository;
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
public class PaymentMethodServiceImpl implements PaymentMethodService {

    private final PaymentMethodRepository paymentMethodRepository;
    private final PaymentMethodLangRepository paymentMethodLangRepository;
    private final VwPaymentMethodRepository vwPaymentMethodRepository;
    private final ConversionService conversionService;
    private final AuthService authService;

    @Override
    @Transactional(readOnly = true)
    public List<PaymentMethodDto> getAll(Long langId) {
        return conversionService.convertListToDto(vwPaymentMethodRepository.findAllByLangId(langId), PaymentMethodDto.class);
    }

    @Override
    public List<PaymentMethodDto> getAllActives(Long langId) {
        return conversionService.convertListToDto(vwPaymentMethodRepository.findAllByLangId(langId), PaymentMethodDto.class);
    }

    @Override
    @Transactional(readOnly = true)
    public PaymentMethodDto getById(Long id, Long langId) {
        final var entity = vwPaymentMethodRepository.findById(new VwPaymentMethodPk(id, langId))
                .orElseThrow(() -> new RuntimeException("Payment method not found for id: " + id));
        return conversionService.convertToDto(entity, PaymentMethodDto.class);
    }

    @Override
    public PaymentMethodDto save(PaymentMethodDto paymentMethodDto, Long langId) {
        if (paymentMethodDto == null) return null;
        final var paymentMethodSaved = paymentMethodRepository.saveAndFlush(conversionService.convertToEntity(paymentMethodDto, PaymentMethod.class));
        paymentMethodDto.setId(paymentMethodSaved.getId());
        saveOrUpdateLang(paymentMethodDto, langId);
        return getById(paymentMethodDto.getId(), paymentMethodDto.getLangId());
    }

    @Override
    public PaymentMethodDto addOrReplaceLang(PaymentMethodDto paymentMethodDto, Long langId) {
        if (paymentMethodDto == null) return null;
        saveOrUpdateLang(paymentMethodDto, langId);
        return getById(paymentMethodDto.getId(), paymentMethodDto.getLangId());
    }

    private PaymentMethodsLang saveOrUpdateLang(PaymentMethodDto paymentMethodDto, Long langId) {
        if (paymentMethodDto == null) return null;
        if (paymentMethodDto.getLangId() == null) paymentMethodDto.setLangId(langId);
        final var entity = paymentMethodLangRepository
                .findById(new PaymentMethodsLangPk(paymentMethodDto.getId(), paymentMethodDto.getLangId()))
                .map(lang -> {
                    lang.setDescription(paymentMethodDto.getDescription());
                    return lang;
                })
                .orElseGet(() -> conversionService.convertToEntity(paymentMethodDto, PaymentMethodsLang.class));
        return paymentMethodLangRepository.saveAndFlush(entity);
    }

    @Override
    public void delete(Long id) {
        paymentMethodRepository.findById(id).ifPresent(paymentMethod -> {
            paymentMethod.setDeleteOn(Instant.now());
            paymentMethod.setDeleteBy(authService.getPrincipalSub());
            paymentMethodRepository.save(paymentMethod);
        });
    }
}
