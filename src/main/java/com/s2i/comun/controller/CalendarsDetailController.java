package com.s2i.comun.controller;

import com.s2i.comun.dtos.CalendarDetailDto;
import com.s2i.comun.dtos.JsonResponse;
import com.s2i.comun.services.CalendarsDetailManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/calendar-details")
@Slf4j
@RequiredArgsConstructor
public class CalendarsDetailController {
    private final CalendarsDetailManager calendarDetailsManager;


    @GetMapping
    public JsonResponse<List<CalendarDetailDto>> getAll(Long langId) {
        try {
            final var result = calendarDetailsManager.getAll(langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @GetMapping("by-calendar/{calendarId}")
    public JsonResponse<List<CalendarDetailDto>> getByCalendarId(@PathVariable Long calendarId, Long langId) {
        try {
            final var result = calendarDetailsManager.getAllByCalendar(calendarId, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public JsonResponse<CalendarDetailDto> getById(@PathVariable Long id, Long langId) {
        try {
            final var result = calendarDetailsManager.getById(id, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @PostMapping
    public JsonResponse<CalendarDetailDto> save(@RequestBody CalendarDetailDto calendarDetailDto, Long langId) {
        try {
            final var result = calendarDetailsManager.save(calendarDetailDto, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public JsonResponse<CalendarDetailDto> update(@PathVariable Long id, @RequestBody CalendarDetailDto calendarDetailDto, Long langId) {
        try {
            if (calendarDetailDto != null && calendarDetailDto.getId() == null) calendarDetailDto.setId(id);
            final var result = calendarDetailsManager.save(calendarDetailDto, langId);
            return JsonResponse.ok(result);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public JsonResponse<?> delete(@PathVariable Long id) {
        try {
            calendarDetailsManager.delete(id);
            return JsonResponse.ok(null);
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            return JsonResponse.error(e.getMessage());
        }
    }
}
