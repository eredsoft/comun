package com.s2i.comun.controller;

import com.s2i.comun.dtos.JsonResponse;
import com.s2i.comun.dtos.TaxTypesDto;
import com.s2i.comun.services.TaxTypesManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/taxTypes")
@Slf4j
@RequiredArgsConstructor
public class TaxTypesController {
    
    private final TaxTypesManager taxTypesManager;

    @GetMapping
    public JsonResponse<List<TaxTypesDto>> getAll(Long langId) {
        try {
            final var result = taxTypesManager.getAll(langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public JsonResponse<TaxTypesDto> getById(@PathVariable Long id, Long langId) {
        try {
            final var result = taxTypesManager.getById(id, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @PostMapping
    public JsonResponse<TaxTypesDto> save(@RequestBody TaxTypesDto taxTypesDto, Long langId) {
        try {
            final var result = taxTypesManager.save(taxTypesDto, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @PostMapping("/lang")
    public JsonResponse<TaxTypesDto> addOrReplaceLang(@RequestBody TaxTypesDto taxTypesDto, Long langId) {
        try {
            final var result = taxTypesManager.addOrReplaceLang(taxTypesDto, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public JsonResponse<TaxTypesDto> update(@PathVariable Long id, @RequestBody TaxTypesDto taxTypesDto, Long langId) {
        try {
            if (taxTypesDto != null && taxTypesDto.getId() == null) taxTypesDto.setId(id);
            final var result = taxTypesManager.save(taxTypesDto, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public JsonResponse<?> delete(@PathVariable Long id) {
        try {
            taxTypesManager.delete(id);
            return JsonResponse.ok(null);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }
}
