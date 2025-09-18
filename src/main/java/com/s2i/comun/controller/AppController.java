package com.s2i.comun.controller;

import com.s2i.comun.dtos.JsonResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/app")
@Slf4j
public class AppController {

    @Value("${app.version}")
    private String appVersion;

    @Value("${spring.application.name}")
    private String appName;

    @GetMapping("/version")
    private JsonResponse<Object> appVersion() {
        return JsonResponse.ok(appName + ": {" + appVersion + "}");
    }

}
