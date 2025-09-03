package ru.giv13.infocrm.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.giv13.infocrm.user.User;

@Controller
@RequestMapping("auth")
public class AuthController {
    @Value("${remember.name}")
    private String rememberName;

    @GetMapping("login")
    public String login(@AuthenticationPrincipal User principal, Model model) {
        if (principal != null) {
            return "redirect:/";
        }
        model.addAttribute("rememberName", rememberName);
        return "auth/login";
    }
}
