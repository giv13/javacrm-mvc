package ru.giv13.infocrm.system;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import ru.giv13.infocrm.response.Noty;
import ru.giv13.infocrm.response.Response;

import java.util.*;

@RestControllerAdvice
public class RestExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Response> handleValidationExceptions(MethodArgumentNotValidException exception) {
        BindingResult bindingResult = exception.getBindingResult();
        Map<String, List<String>> errors = new HashMap<>();
        bindingResult.getFieldErrors().forEach(error -> {
            errors.computeIfAbsent(error.getField(), k -> new ArrayList<>()).add(StringUtils.capitalize(Optional.ofNullable(error.getDefaultMessage()).orElse("")));
        });
        return ResponseEntity.unprocessableEntity().body(new Response(new Noty(Noty.NotyType.ERROR, "Ошибка валидации"), errors));
    }

    @ExceptionHandler(Exception.class)
    private ResponseEntity<Response> onException(Exception exception, HttpServletRequest request) {
        if (!"XMLHttpRequest".equals(request.getHeader("X-Requested-With"))) {
            throw new RuntimeException(exception);
        }
        return ResponseEntity.internalServerError().body(new Response(new Noty(Noty.NotyType.ERROR, "Ошибка: " + exception.getMessage())));
    }
}
