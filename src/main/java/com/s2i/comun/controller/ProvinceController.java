package com.s2i.comun.controller;

import com.s2i.comun.dtos.JsonResponse;
import com.s2i.comun.dtos.ProvinceDto;
import com.s2i.comun.services.ProvinceManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/provinces")
@Slf4j
@RequiredArgsConstructor
public class ProvinceController {

    private final ProvinceManager provinceManager;

    @GetMapping
    public JsonResponse<List<ProvinceDto>> getAll(Long langId) {
        try {
            final var result = provinceManager.getAll(langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public JsonResponse<ProvinceDto> getById(@PathVariable Long id, Long langId) {
        try {
            final var result = provinceManager.getById(id, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @GetMapping("/by-community/{communityId}")
    public JsonResponse<List<ProvinceDto>> getByCommunity(@PathVariable Long communityId, Long langId) {
        try {
            final var result = provinceManager.getAllByCommunity(communityId, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @PostMapping
    public JsonResponse<ProvinceDto> save(@RequestBody ProvinceDto provinceDto, Long langId) {
        try {
            final var result = provinceManager.save(provinceDto, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @PostMapping("/lang")
    public JsonResponse<ProvinceDto> addLang(@RequestBody ProvinceDto provinceDto, Long langId) {
        try {
            final var result = provinceManager.addOrReplaceLang(provinceDto, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public JsonResponse<ProvinceDto> update(@PathVariable Long id, @RequestBody ProvinceDto provinceDto, Long langId) {
        try {
            if (provinceDto != null && provinceDto.getId() == null) provinceDto.setId(id);
            final var result = provinceManager.updateProvince(provinceDto, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public JsonResponse<?> delete(@PathVariable Long id) {
        try {
            provinceManager.delete(id);
            return JsonResponse.ok(null);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }
}
