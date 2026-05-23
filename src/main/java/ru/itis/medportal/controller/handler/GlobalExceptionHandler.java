package ru.itis.medportal.controller.handler;

import io.minio.errors.MinioException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import ru.itis.medportal.exception.ServiceException;
import ru.itis.medportal.exception.message.ExceptionMessage;
import java.util.stream.Collectors;


@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Object handleValidationExceptions(
            MethodArgumentNotValidException ex, Model model, HttpServletRequest request, HttpServletResponse response) {

        String allErrors = ex.getBindingResult().getAllErrors().stream()
                .map(error -> error.getDefaultMessage())
                .collect(Collectors.joining(", "));

        if (isAjaxRequest(request)) {
            ExceptionMessage exceptionMessage = new ExceptionMessage();
            exceptionMessage.setMessage(allErrors);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(exceptionMessage);
        }

        response.setStatus(HttpStatus.BAD_REQUEST.value());
        model.addAttribute("message", allErrors);
        model.addAttribute("exceptionName", ex.getClass().getName());

        return "error/400";
    }

    @ExceptionHandler(ServiceException.class)
    public Object handleServiceException(ServiceException ex, HttpServletRequest request,HttpServletResponse response, Model model) {
        if (isAjaxRequest(request)) {
            ExceptionMessage exceptionMessage = new ExceptionMessage();
            exceptionMessage.setMessage(ex.getMessage());
            exceptionMessage.setExceptionName(ex.getClass().getName());
            return ResponseEntity.status(ex.getStatus()).body(exceptionMessage);
        }
        response.setStatus(ex.getStatus().value());
        model.addAttribute("message", ex.getMessage());
        model.addAttribute("exceptionName", ex.getClass().getName());
        return String.format("error/%s",ex.getStatus().value());
    }

    @ExceptionHandler(MinioException.class)
    public Object handleMinioException(MinioException ex, HttpServletRequest request,HttpServletResponse response, Model model) {
        if (isAjaxRequest(request)) {
            ExceptionMessage exceptionMessage = new ExceptionMessage();
            exceptionMessage.setMessage(ex.getMessage());
            exceptionMessage.setExceptionName(ex.getClass().getName());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(exceptionMessage);
        }
        response.setStatus(HttpStatus.BAD_REQUEST.value());
        model.addAttribute("message", ex.getMessage());
        model.addAttribute("exceptionName", ex.getClass().getName());
        return String.format("error/%s",HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public Object handleUnexpectedException(
            Exception ex, Model model,HttpServletRequest request, HttpServletResponse response) {

        if (isAjaxRequest(request)) {
            ExceptionMessage exceptionMessage = new ExceptionMessage();
            exceptionMessage.setMessage(ex.getMessage());
            exceptionMessage.setExceptionName(ex.getClass().getName());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(exceptionMessage);
        }
        response.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
        model.addAttribute("message", ex.getMessage());
        model.addAttribute("exceptionName", ex.getClass().getName());
        return "error/500";
    }

    private boolean isAjaxRequest(HttpServletRequest request) {
        return "XMLHttpRequest".equals(request.getHeader("X-Requested-With")) ||
               request.getHeader("Accept") != null && 
               request.getHeader("Accept").contains("application/json");
    }
}
