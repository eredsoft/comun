package com.s2i.comun.controller;

import com.s2i.comun.dtos.CurrencyDto;
import com.s2i.comun.dtos.JsonResponse;
import com.s2i.comun.services.CurrencyManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/currencies")
@Slf4j
@RequiredArgsConstructor
public class CurrencyController {

    private final CurrencyManager currencyManager;

    @GetMapping
    public JsonResponse<List<CurrencyDto>> getAll(Long langId) {
        try {
            final var result = currencyManager.getAll(langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public JsonResponse<CurrencyDto> getById(@PathVariable Long id, Long langId) {
        try {
            final var result = currencyManager.getById(id, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @PostMapping
    public JsonResponse<CurrencyDto> save(@RequestBody CurrencyDto currencyDto, Long langId) {
        try {
            final var result = currencyManager.save(currencyDto, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @PostMapping("/lang")
    public JsonResponse<CurrencyDto> addLang(@RequestBody CurrencyDto currencyDto, Long langId) {
        try {
            final var result = currencyManager.addOrReplaceLang(currencyDto, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public JsonResponse<CurrencyDto> update(@PathVariable Long id, @RequestBody CurrencyDto currencyDto, Long langId) {
        try {
            if (currencyDto != null && currencyDto.getId() == null) currencyDto.setId(id);
            final var result = currencyManager.updateCurrency(currencyDto, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public JsonResponse<?> delete(@PathVariable Long id) {
        try {
            currencyManager.delete(id);
            return JsonResponse.ok(null);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

}
