package ru.giv13.infocrm.security;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.rememberme.PersistentTokenBasedRememberMeServices;
import org.springframework.security.web.authentication.rememberme.PersistentTokenRepository;

public class RememberMeServices extends PersistentTokenBasedRememberMeServices {
    private final PersistentTokenRepository tokenRepository;

    public RememberMeServices(String key, UserDetailsService userDetailsService, PersistentTokenRepository tokenRepository) {
        super(key, userDetailsService, tokenRepository);
        this.tokenRepository = tokenRepository;
    }

    @Override
    public void logout(HttpServletRequest request, HttpServletResponse response, Authentication authentication) {
        String rememberMeCookie = extractRememberMeCookie(request);
        if (rememberMeCookie != null && !rememberMeCookie.isEmpty()) {
            String[] cookieTokens = decodeCookie(rememberMeCookie);
            if (cookieTokens.length >= 2) {
                tokenRepository.removeUserTokens(cookieTokens[0]);
            }
        }
        cancelCookie(request, response);
    }
}
