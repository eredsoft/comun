package com.s2i.comun.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class JsonResponse<T> {
    private boolean success;
    private String message;
    private T root;

    public static <T> JsonResponse<T> ok (T root) {
        return ok(root, null);
    }
    public static <T> JsonResponse<T> ok (T root, String message) {
        return new JsonResponse<>(true, message, root);
    }

    public static <T> JsonResponse<T> error (String message) {
        return error(message, null);
    }

    public static <T> JsonResponse<T> error (String message, T root) {
        return new JsonResponse<>(false, message, root);
    }
}
