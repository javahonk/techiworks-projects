package com.example.orders;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Component
class TokenFilter extends OncePerRequestFilter {
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {
        boolean inside = StackWalker.getInstance().walk(s -> s.anyMatch(f -> f.getClassName().contains("FilterChainProxy")));
        System.out.println("TokenFilter runs, inside of the security chain: " + inside);
        if ("Bearer good".equals(request.getHeader("Authorization"))) {
            var user = new UsernamePasswordAuthenticationToken("ann", null, AuthorityUtils.createAuthorityList("ROLE_ADMIN"));
            var context = SecurityContextHolder.createEmptyContext();
            context.setAuthentication(user);
            SecurityContextHolder.setContext(context);
        }
        chain.doFilter(request, response);
    }
}
