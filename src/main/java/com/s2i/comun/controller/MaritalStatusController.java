package com.s2i.comun.controller;

import com.s2i.comun.dtos.JsonResponse;
import com.s2i.comun.dtos.MaritalStatusDto;
import com.s2i.comun.services.MaritalStatusManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/marital-status")
@Slf4j
@RequiredArgsConstructor
public class MaritalStatusController {

    private final MaritalStatusManager maritalStatusManager;

    @GetMapping
    public JsonResponse<List<MaritalStatusDto>> getAll(Long langId) {
        try {
            final var result = maritalStatusManager.getAll(langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public JsonResponse<MaritalStatusDto> getById(@PathVariable Long id, Long langId) {
        try {
            final var result = maritalStatusManager.getById(id, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @PostMapping
    public JsonResponse<MaritalStatusDto> save(@RequestBody MaritalStatusDto maritalStatusDto, Long langId) {
        try {
            final var result = maritalStatusManager.save(maritalStatusDto, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @PostMapping("/lang")
    public JsonResponse<MaritalStatusDto> addOrReplaceLang(@RequestBody MaritalStatusDto maritalStatusDto, Long langId) {
        try {
            final var result = maritalStatusManager.addOrReplaceLang(maritalStatusDto, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public JsonResponse<MaritalStatusDto> update(@PathVariable Long id, @RequestBody MaritalStatusDto maritalStatusDto, Long langId) {
        try {
            if (maritalStatusDto != null && maritalStatusDto.getId() == null) maritalStatusDto.setId(id);
            final var result = maritalStatusManager.save(maritalStatusDto, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public JsonResponse<?> delete(@PathVariable Long id) {
        try {
            maritalStatusManager.delete(id);
            return JsonResponse.ok(null);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

}
