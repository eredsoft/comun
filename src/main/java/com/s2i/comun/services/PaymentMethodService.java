package com.s2i.comun.services;

import com.s2i.comun.dtos.PaymentMethodDto;

import java.util.List;

public interface PaymentMethodService {
    List<PaymentMethodDto> getAll(Long langId);
    List<PaymentMethodDto> getAllActives(Long langId);
    PaymentMethodDto getById(Long id, Long langId);
    PaymentMethodDto save(PaymentMethodDto paymentMethodDto, Long langId);
    PaymentMethodDto addOrReplaceLang(PaymentMethodDto paymentMethodDto, Long langId);
    void delete(Long id);
}
