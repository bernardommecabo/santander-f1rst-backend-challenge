package br.com.f1rst.employee_manager.handlers.exceptions;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;

public record ErrorApiResponse(
        String message,

        @JsonInclude(JsonInclude.Include.NON_EMPTY)
        List<String> description
) {
    public ErrorApiResponse(String message) {
        this(message, List.of());
    }
}
