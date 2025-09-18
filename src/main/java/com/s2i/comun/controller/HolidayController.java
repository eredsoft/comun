package com.s2i.comun.controller;

import com.s2i.comun.dtos.HolidayDto;
import com.s2i.comun.dtos.JsonResponse;
import com.s2i.comun.services.HolidayManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/holidays")
@Slf4j
@RequiredArgsConstructor
public class HolidayController {
    
    private final HolidayManager holidayManager;

    @GetMapping
    public JsonResponse<List<HolidayDto>> getAll(Long langId) {
        try {
            final var result = holidayManager.getAll(langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @GetMapping("/{calendarId}/{year}")
    public JsonResponse<List<HolidayDto>> getAllByCalendarId(@PathVariable Long calendarId, @PathVariable Integer year, Long langId) {
        try {
            final var result = holidayManager.getAllByCalendarId(calendarId, langId, year);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public JsonResponse<HolidayDto> getById(@PathVariable Long id, Long langId) {
        try {
            final var result = holidayManager.getById(id, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }
    
    @GetMapping("/by-holiday-type/{holidayTypeId}")
    public JsonResponse<List<HolidayDto>> getAllByHolidayType(@PathVariable Long holidayTypeId, Long langId) {
        try {
            final var result = holidayManager.getAllByHolidayType(holidayTypeId, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @PostMapping
    public JsonResponse<HolidayDto> save(@RequestBody HolidayDto holidayDto, Long langId) {
        try {
            final var result = holidayManager.save(holidayDto, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @PostMapping("/lang")
    public JsonResponse<HolidayDto> addLang(@RequestBody HolidayDto holidayDto, Long langId) {
        try {
            final var result = holidayManager.addOrReplaceLang(holidayDto, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public JsonResponse<HolidayDto> update(@PathVariable Long id, @RequestBody HolidayDto holidayDto, Long langId) {
        try {
            if (holidayDto != null && holidayDto.getId() == null) holidayDto.setId(id);
            final var result = holidayManager.save(holidayDto, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public JsonResponse<?> delete(@PathVariable Long id) {
        try {
            holidayManager.delete(id);
            return JsonResponse.ok(null);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

}
