package com.sunnastyy.shoponline.http.controller.advice;

import com.sunnastyy.shoponline.dto.AuthenticatedUser;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice(basePackages = "com.sunnastyy.shoponline.http.controller")
@RequiredArgsConstructor
public class SecurityModelAdvice {

    @ModelAttribute
    public void addSecurityAttributes(Model model, @AuthenticationPrincipal AuthenticatedUser user) {
        model.addAttribute("authenticatedUser", user);
    }
}
