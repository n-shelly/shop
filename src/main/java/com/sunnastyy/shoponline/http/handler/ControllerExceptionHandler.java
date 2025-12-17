package com.sunnastyy.shoponline.http.handler;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.web.error.ErrorAttributeOptions;
import org.springframework.boot.web.servlet.error.ErrorAttributes;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.util.Map;

@RequiredArgsConstructor
@ControllerAdvice(basePackages = "com.sunnastyy.shoponline.http.controller")
public class ControllerExceptionHandler {

    private final ErrorAttributes errorAttributes;

    @ExceptionHandler(Exception.class)
    public String handleAllExceptions(Model model, WebRequest request) {
        Map<String, Object> errors = errorAttributes.getErrorAttributes(
                request,
                ErrorAttributeOptions.defaults()
        );


        Object status = errors.get("status");
        int statusCode = (status != null) ? Integer.parseInt(status.toString()) : 500;

        model.addAttribute("status", statusCode);
        model.addAttribute("error", errors.get("error"));
        model.addAttribute("message", errors.get("message"));
        model.addAttribute("path", errors.get("path"));
        model.addAttribute("timestamp", errors.get("timestamp"));

        if (statusCode == 404) {
            return "error/404";
        } else if (statusCode == 403) {
            return "error/403";
        } else {
            return "error/5xx";
        }
    }
}
