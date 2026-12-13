package org.example.urlshortener.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.urlshortener.service.RateLimitService;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class RateLimitFilter extends OncePerRequestFilter
{
    private final RateLimitService rateLimitService;
    public RateLimitFilter(RateLimitService rateLimitService)
    {
        this.rateLimitService = rateLimitService;

    }

    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain

    ) throws IOException, ServletException
    {

        // Apply rate limiting only to URL creation API

        if(!request.getMethod().equals("POST")||
                (!request.getServletPath().equals("/api/urls/shorten")))
        {
            filterChain.doFilter(request,response);
            return;
        }
        // Get client IP address
        String ipAddress=request.getRemoteAddr();
        //Check rate limit

        boolean allowed= rateLimitService.isAllowed(ipAddress);

        if(!allowed)
        {
            response.setStatus(429);
            response.setContentType("application/json");
            response.getWriter().write(" \"{\\\"message\\\":\\\"Too many requests. Please try again later.\\\"}\"");
             return;
        }
        if (!allowed) {
            response.setStatus(429);
            response.setContentType("application/json");

            response.getWriter().write(
                    "{\"message\":\"Too many requests. Please try again later.\"}"
            );

            return;
        }

        filterChain.doFilter(request, response);
    }
}
