package com.s2i.comun.controller;

import com.s2i.comun.dtos.CityDto;
import com.s2i.comun.dtos.JsonResponse;
import com.s2i.comun.dtos.VwHierarchyDescriptionDto;
import com.s2i.comun.services.CityManager;
import com.s2i.comun.services.VwHierarchyDescriptionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cities")
@Slf4j
@RequiredArgsConstructor
public class CityController {

    private final CityManager cityManager;
    private final VwHierarchyDescriptionService vwHierarchyDescriptionService;

    @GetMapping
    public JsonResponse<List<CityDto>> getAll(Long langId) {
        try {
            final var result = cityManager.getAll(langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public JsonResponse<CityDto> getById(@PathVariable Long id, Long langId) {
        try {
            final var result = cityManager.getById(id, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @GetMapping("/by-province/{provinceId}")
    public JsonResponse<List<CityDto>> getAllByProvince(@PathVariable Long provinceId, Long langId) {
        try {
            final var result = cityManager.getAllByProvince(provinceId, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @PostMapping
    public JsonResponse<CityDto> save(@RequestBody CityDto cityDto, Long langId) {
        try {
            final var result = cityManager.save(cityDto, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @PostMapping("/lang")
    public JsonResponse<CityDto> addLang(@RequestBody CityDto cityDto, Long langId) {
        try {
            final var result = cityManager.addOrReplaceLang(cityDto, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public JsonResponse<CityDto> update(@PathVariable Long id, @RequestBody CityDto cityDto, Long langId) {
        try {
            if (cityDto != null && cityDto.getId() == null) cityDto.setId(id);
            final var result = cityManager.updateCity(cityDto, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public JsonResponse<?> delete(@PathVariable Long id) {
        try {
            cityManager.delete(id);
            return JsonResponse.ok(null);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @GetMapping("/hierarchy/{cityId}")
    public JsonResponse<VwHierarchyDescriptionDto> getHierarchy(@PathVariable Long cityId, Long langId) {
        try {
            final var result = vwHierarchyDescriptionService.getByCityIdAndLangId(cityId, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

}
