package com.s2i.comun.controller;

import com.s2i.comun.dtos.GenderDto;
import com.s2i.comun.dtos.JsonResponse;
import com.s2i.comun.services.GenderManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/gender")
@Slf4j
@RequiredArgsConstructor
public class GenderController {
    
    private final GenderManager genderManager;

    @GetMapping
    public JsonResponse<List<GenderDto>> getAll(Long langId) {
        try {
            final var result = genderManager.getAll(langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public JsonResponse<GenderDto> getById(@PathVariable Long id, Long langId) {
        try {
            final var result = genderManager.getById(id, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @PostMapping
    public JsonResponse<GenderDto> save(@RequestBody GenderDto genderDto, Long langId) {
        try {
            final var result = genderManager.save(genderDto, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @PostMapping("/lang")
    public JsonResponse<GenderDto> addOrReplaceLang(@RequestBody GenderDto genderDto, Long langId) {
        try {
            final var result = genderManager.addOrReplaceLang(genderDto, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public JsonResponse<GenderDto> update(@PathVariable Long id, @RequestBody GenderDto genderDto, Long langId) {
        try {
            if (genderDto != null && genderDto.getId() == null) genderDto.setId(id);
            final var result = genderManager.save(genderDto, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public JsonResponse<?> delete(@PathVariable Long id) {
        try {
            genderManager.delete(id);
            return JsonResponse.ok(null);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }
}
