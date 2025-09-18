package com.s2i.comun.controller;

import com.s2i.comun.dtos.CalendarDto;
import com.s2i.comun.dtos.JsonResponse;
import com.s2i.comun.services.CalendarManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/calendars")
@Slf4j
@RequiredArgsConstructor
public class CalendarController {
    private final CalendarManager calendarManager;

    @GetMapping
    public JsonResponse<List<CalendarDto>> getAll(Long langId) {
        try {
            final var result = calendarManager.getAll(langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public JsonResponse<CalendarDto> getById(@PathVariable Long id, Long langId) {
        try {
            final var result = calendarManager.getById(id, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @PostMapping
    public JsonResponse<CalendarDto> save(@RequestBody CalendarDto calendarDto, Long langId) {
        try {
            final var result = calendarManager.save(calendarDto, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @PostMapping("/lang")
    public JsonResponse<CalendarDto> addLang(@RequestBody CalendarDto calendarDto, Long langId) {
        try {
            final var result = calendarManager.addOrReplaceLang(calendarDto, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public JsonResponse<CalendarDto> update(@PathVariable Long id, @RequestBody CalendarDto calendarDto, Long langId) {
        try {
            if (calendarDto != null && calendarDto.getId() == null) calendarDto.setId(id);
            final var result = calendarManager.save(calendarDto, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public JsonResponse<?> delete(@PathVariable Long id) {
        try {
            calendarManager.delete(id);
            return JsonResponse.ok(null);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }
}
