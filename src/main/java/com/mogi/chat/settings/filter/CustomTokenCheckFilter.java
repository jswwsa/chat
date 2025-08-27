package com.mogi.chat.settings.filter;

import com.dtcenter.dtlab.settings.jwt.JwtProvider;
import com.dtcenter.dtlab.type.TokenStatus;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

public class CustomTokenCheckFilter extends OncePerRequestFilter {

    private final JwtProvider jwtProvider;

    public CustomTokenCheckFilter(JwtProvider jwtProvider) {
        this.jwtProvider = jwtProvider;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        if (request.getHeader("Authorization") != null) {
            String token = jwtProvider.resolveToken(request, "Authorization");

            if (token != null && jwtProvider.read(token, null).equals(TokenStatus.EXPIRED_EXCEPTION)) {
                String refresh = jwtProvider.resolveToken(request, "Refresh");

                if (jwtProvider.read(refresh, null).equals(TokenStatus.VALIDATE)) {
                    String accessToken = jwtProvider.reIssueAccessToken(refresh);
                    System.out.println(accessToken);
                    response.setHeader("Authorization", "bearer " + accessToken);
                }
            }
        }

        filterChain.doFilter(request, response);
    }
}
