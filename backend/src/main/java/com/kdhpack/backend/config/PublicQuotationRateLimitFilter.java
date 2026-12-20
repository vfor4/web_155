package com.kdhpack.backend.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.kdhpack.backend.common.api.ApiErrorResponse;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.time.Instant;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

@Component
public class PublicQuotationRateLimitFilter extends OncePerRequestFilter {
    private static final int MAX_TRACKED_CLIENTS = 10_000;
    private final ObjectMapper objectMapper;
    private final int maxRequests;
    private final long windowMillis;
    private final Map<String, Window> windows = new LinkedHashMap<>();

    public PublicQuotationRateLimitFilter(
            ObjectMapper objectMapper,
            @Value("${app.quotations.rate-limit.max-requests:5}") int maxRequests,
            @Value("${app.quotations.rate-limit.window-seconds:600}") long windowSeconds
    ) {
        this.objectMapper = objectMapper;
        this.maxRequests = Math.max(1, maxRequests);
        this.windowMillis = Math.max(1, windowSeconds) * 1000;
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        return !"POST".equalsIgnoreCase(request.getMethod())
                || !"/api/v1/public/quotations".equals(request.getRequestURI());
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {
        long now = System.currentTimeMillis();
        long retryAfterMillis = check(request.getRemoteAddr(), now);
        if (retryAfterMillis > 0) {
            response.setStatus(429);
            response.setContentType(MediaType.APPLICATION_JSON_VALUE);
            response.setHeader("Retry-After", Long.toString(Math.max(1, (retryAfterMillis + 999) / 1000)));
            objectMapper.writeValue(response.getOutputStream(), new ApiErrorResponse(Instant.now(), 429,
                    "RATE_LIMITED", "Too many quotation requests. Please try again later.", request.getRequestURI(), java.util.List.of()));
            return;
        }
        chain.doFilter(request, response);
    }

    private synchronized long check(String client, long now) {
        String key = client == null || client.isBlank() ? "unknown" : client;
        Window window = windows.get(key);
        if (window == null || now - window.startedAt >= windowMillis) {
            if (window == null && windows.size() >= MAX_TRACKED_CLIENTS) {
                Iterator<String> oldest = windows.keySet().iterator();
                if (oldest.hasNext()) windows.remove(oldest.next());
            }
            windows.put(key, new Window(now, 1));
            return 0;
        }
        if (window.count >= maxRequests) return windowMillis - (now - window.startedAt);
        window.count++;
        return 0;
    }

    private static final class Window {
        private final long startedAt;
        private int count;
        private Window(long startedAt, int count) { this.startedAt = startedAt; this.count = count; }
    }
}
