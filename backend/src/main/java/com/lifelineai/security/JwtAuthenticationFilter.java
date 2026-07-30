package com.lifelineai.security;

import java.io.IOException;

import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;

    public JwtAuthenticationFilter(
            JwtService jwtService,
            UserDetailsService userDetailsService) {

        this.jwtService = jwtService;
        this.userDetailsService = userDetailsService;

        System.out.println("================================================");
        System.out.println(" JwtAuthenticationFilter Bean Created");
        System.out.println("================================================");
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        System.out.println();
        System.out.println("============== JWT FILTER START ==============");
        System.out.println("Request URI : " + request.getRequestURI());

        String authHeader = request.getHeader(HttpHeaders.AUTHORIZATION);

        if (authHeader == null) {
            System.out.println("Authorization header not found.");
            filterChain.doFilter(request, response);
            return;
        }

        System.out.println("Authorization Header : " + authHeader);

        if (!authHeader.startsWith("Bearer ")) {
            System.out.println("Bearer token missing.");
            filterChain.doFilter(request, response);
            return;
        }

        String token = authHeader.substring(7);

        try {

            String email = jwtService.extractEmail(token);

            System.out.println("JWT Email : " + email);

            if (email != null &&
                    SecurityContextHolder.getContext().getAuthentication() == null) {

                UserDetails userDetails =
                        userDetailsService.loadUserByUsername(email);

                System.out.println("Loaded User : "
                        + userDetails.getUsername());

                boolean valid =
                        jwtService.isTokenValid(token, userDetails);

                System.out.println("JWT Valid : " + valid);

                if (valid) {

                    UsernamePasswordAuthenticationToken authentication =
                            new UsernamePasswordAuthenticationToken(
                                    userDetails,
                                    null,
                                    userDetails.getAuthorities());

                    authentication.setDetails(
                            new WebAuthenticationDetailsSource()
                                    .buildDetails(request));

                    SecurityContextHolder.getContext()
                            .setAuthentication(authentication);

                    System.out.println("Authentication stored in SecurityContext.");
                }

            } else {
                System.out.println("Authentication already exists or email is null.");
            }

        } catch (JwtException ex) {

            System.out.println("JWT Exception : " + ex.getMessage());
            SecurityContextHolder.clearContext();

        } catch (Exception ex) {

            System.out.println("Unexpected Exception : " + ex.getMessage());
            ex.printStackTrace();
            SecurityContextHolder.clearContext();
        }

        System.out.println("============== JWT FILTER END ================");
        System.out.println();

        filterChain.doFilter(request, response);
    }
}