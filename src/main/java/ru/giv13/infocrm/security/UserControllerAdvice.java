package ru.giv13.infocrm.security;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;
import ru.giv13.infocrm.user.User;

@ControllerAdvice
public class UserControllerAdvice {
    @ModelAttribute("principal")
    public User getCurrentUser(@AuthenticationPrincipal User principal) {
        return principal;
    }
}
