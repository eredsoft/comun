package com.s2i.comun.controller;

import com.s2i.comun.dtos.CommunityDto;
import com.s2i.comun.dtos.JsonResponse;
import com.s2i.comun.services.CommunityManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/communities")
@Slf4j
@RequiredArgsConstructor
public class CommunityController {
    private final CommunityManager communityManager;

    @GetMapping
    public JsonResponse<List<CommunityDto>> getAll(Long langId) {
        try {
            final var result = communityManager.getAll(langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error recuperando el listado de comunidades: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public JsonResponse<CommunityDto> getById(@PathVariable Long id, Long langId) {
        try {
            final var result = communityManager.getById(id, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error recuperando la comunidad con id: {}", id, e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @GetMapping("/by-country/{countryId}")
    public JsonResponse<List<CommunityDto>> getByCountry(@PathVariable Long countryId, Long langId) {
        try {
            final var result = communityManager.getAllByCountry(countryId, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error recuperando las comunidades por país con id: {}", countryId, e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @PostMapping
    public JsonResponse<CommunityDto> save(@RequestBody CommunityDto communityDto, Long langId) {
        try {
            final var result = communityManager.save(communityDto, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error guardando la comunidad: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @PostMapping("/lang")
    public JsonResponse<CommunityDto> addLang(@RequestBody CommunityDto communityDto, Long langId) {
        try {
            final var result = communityManager.addOrReplaceLang(communityDto, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error guardando el lang en la comunidad: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public JsonResponse<CommunityDto> update(@PathVariable Long id, @RequestBody CommunityDto communityDto, Long langId) {
        try {
            if (communityDto != null && communityDto.getId() == null) communityDto.setId(id);
            final var result = communityManager.upadateCommunity(communityDto, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error actualizando la comunidad con id: {}", id, e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public JsonResponse<?> delete(@PathVariable Long id) {
        try {
            communityManager.delete(id);
            return JsonResponse.ok(null);
        } catch (Exception e) {
            log.error("Error eliminando la comunidad con id: {}", id, e);
            return JsonResponse.error(e.getMessage());
        }
    }
}
