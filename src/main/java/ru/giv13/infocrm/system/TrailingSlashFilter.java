package ru.giv13.infocrm.system;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class TrailingSlashFilter extends OncePerRequestFilter {
    @Override
    protected void doFilterInternal(HttpServletRequest request, @NonNull HttpServletResponse response, @NonNull FilterChain filterChain) throws ServletException, IOException {
        String requestURI = request.getRequestURI();
        if (requestURI.endsWith("/") && !requestURI.equals("/")) {
            String newUri = requestURI.substring(0, requestURI.length() - 1);
            String queryString = request.getQueryString();
            if (queryString != null) {
                newUri += "?" + queryString;
            }
            response.setStatus(HttpStatus.MOVED_PERMANENTLY.value());
            response.setHeader("Location", newUri);
            return;
        }
        filterChain.doFilter(request, response);
    }
}
