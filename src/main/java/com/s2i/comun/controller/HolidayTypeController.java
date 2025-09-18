package com.s2i.comun.controller;

import com.s2i.comun.dtos.HolidayTypeDto;
import com.s2i.comun.dtos.JsonResponse;
import com.s2i.comun.services.HolidayTypeManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/holiday-types")
@Slf4j
@RequiredArgsConstructor
public class HolidayTypeController {
    
    private final HolidayTypeManager holidayTypeManager;

    @GetMapping
    public JsonResponse<List<HolidayTypeDto>> getAll(Long langId) {
        try {
            final var result = holidayTypeManager.getAll(langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public JsonResponse<HolidayTypeDto> getById(@PathVariable Long id, Long langId) {
        try {
            final var result = holidayTypeManager.getById(id, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @PostMapping
    public JsonResponse<HolidayTypeDto> save(@RequestBody HolidayTypeDto holidayTypeDto, Long langId) {
        try {
            final var result = holidayTypeManager.save(holidayTypeDto, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @PostMapping("/lang")
    public JsonResponse<HolidayTypeDto> addLang(@RequestBody HolidayTypeDto holidayTypeDto, Long langId) {
        try {
            final var result = holidayTypeManager.addOrReplaceLang(holidayTypeDto, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public JsonResponse<HolidayTypeDto> update(@PathVariable Long id, @RequestBody HolidayTypeDto holidayTypeDto, Long langId) {
        try {
            if (holidayTypeDto != null && holidayTypeDto.getId() == null) holidayTypeDto.setId(id);
            final var result = holidayTypeManager.save(holidayTypeDto, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public JsonResponse<?> delete(@PathVariable Long id) {
        try {
            holidayTypeManager.delete(id);
            return JsonResponse.ok(null);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }
    
}
