package com.s2i.comun.config.interceptors;

import com.s2i.comun.services.LanguageManager;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.core.MethodParameter;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.support.WebDataBinderFactory;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.method.support.ModelAndViewContainer;

@Component
@RequiredArgsConstructor
public class LangIdArgumentResolver implements HandlerMethodArgumentResolver {

    private final LanguageManager languageManager;

    @Override
    public boolean supportsParameter(MethodParameter parameter) {
        //return parameter.hasParameterAnnotation(RequestParam.class);
        // return true;
        /*return parameter.hasParameterAnnotation(RequestParam.class)
                && Long.class.equals(parameter.getParameterType());*/
        /*return parameter.getParameterType().equals(Long.class)
                && parameter.hasParameterAnnotation(RequestParam.class)
                && !parameter.getParameterAnnotation(RequestParam.class).required();*/
        return parameter.getParameterType().equals(Long.class)
                && "langId".equals(parameter.getParameterName());
    }

    @Override
    public Object resolveArgument(MethodParameter parameter,
                                  ModelAndViewContainer mavContainer,
                                  NativeWebRequest webRequest,
                                  WebDataBinderFactory binderFactory) throws Exception {
        HttpServletRequest request = (HttpServletRequest) webRequest.getNativeRequest();
        final var langId = request.getParameter("langId");
        if (langId == null || langId.isEmpty()) {
            final var locale = request.getLocale();
            final var langIdFromLocale = languageManager.getLangIdFromLocale(locale.toLanguageTag());
            request.setAttribute("langId", langIdFromLocale);
            return langIdFromLocale;
        }
        return Long.parseLong(langId);
    }
}
