package com.s2i.comun.controller;

import com.s2i.comun.dtos.CountryDto;
import com.s2i.comun.dtos.JsonResponse;
import com.s2i.comun.services.CountryManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/countries")
@Slf4j
@RequiredArgsConstructor
public class CountryController {

    private final CountryManager countryManager;

    @GetMapping
    public JsonResponse<List<CountryDto>> getAll(Long langId) {
        try {
            final var result = countryManager.getAll(langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public JsonResponse<CountryDto> getById(@PathVariable Long id, Long langId) {
        try {
            final var result = countryManager.getById(id, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @PostMapping
    public JsonResponse<CountryDto> save(@RequestBody CountryDto countryDto, Long langId) {
        try {
            final var result = countryManager.save(countryDto, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @PostMapping("/lang")
    public JsonResponse<CountryDto> addLang(@RequestBody CountryDto countryDto, Long langId) {
        try {
            final var result = countryManager.addOrReplaceLang(countryDto, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public JsonResponse<CountryDto> update(@PathVariable Long id, @RequestBody CountryDto countryDto, Long langId) {
        try {
            if (countryDto != null && countryDto.getId() == null) countryDto.setId(id);
            final var result = countryManager.updateCountry(countryDto, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public JsonResponse<?> delete(@PathVariable Long id) {
        try {
            countryManager.delete(id);
            return JsonResponse.ok(null);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

}
