package com.s2i.comun.controller;

import com.s2i.comun.dtos.JsonResponse;
import com.s2i.comun.dtos.PaymentMethodDto;
import com.s2i.comun.services.PaymentMethodService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payment-methods")
@RequiredArgsConstructor
@Slf4j
public class PaymentMethodController {

    private final PaymentMethodService paymentMethodService;

    @GetMapping
    public JsonResponse<List<PaymentMethodDto>> getPaymentMethods(Long langId) {
        try {
            final var result = paymentMethodService.getAll(langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }
    @GetMapping("/actives")
    public JsonResponse<List<PaymentMethodDto>> getActivesPaymentMethods(Long langId) {
        try {
            final var result = paymentMethodService.getAllActives(langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @GetMapping("/{paymentMethodId}")
    public JsonResponse<PaymentMethodDto> getPaymentMethod(@PathVariable Long paymentMethodId, Long langId) {
        try {
            final var result = paymentMethodService.getById(paymentMethodId, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @PostMapping
    public JsonResponse<PaymentMethodDto> createPaymentMethod(@RequestBody PaymentMethodDto paymentMethodDto, Long langId) {
        try {
            final var result = paymentMethodService.save(paymentMethodDto, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @DeleteMapping("/{paymentMethodId}")
    public JsonResponse<Boolean> deletePaymentMethod(@PathVariable Long paymentMethodId) {
        try {
            paymentMethodService.delete(paymentMethodId);
            return JsonResponse.ok(true,"Metodo de pago eliminado");
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

}
