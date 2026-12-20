package com.kdhpack.backend.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockFilterChain;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PublicQuotationRateLimitFilterTest {
    @Test
    void capsRequestsFromEachClientWithinConfiguredWindow() throws Exception {
        PublicQuotationRateLimitFilter filter = new PublicQuotationRateLimitFilter(new ObjectMapper().findAndRegisterModules(), 2, 600);
        MockHttpServletRequest first = request("192.0.2.15");
        MockHttpServletResponse firstResponse = new MockHttpServletResponse();
        MockHttpServletResponse secondResponse = new MockHttpServletResponse();
        MockHttpServletResponse limitedResponse = new MockHttpServletResponse();

        filter.doFilter(first, firstResponse, new MockFilterChain());
        filter.doFilter(request("192.0.2.15"), secondResponse, new MockFilterChain());
        filter.doFilter(request("192.0.2.15"), limitedResponse, new MockFilterChain());

        assertEquals(200, firstResponse.getStatus());
        assertEquals(200, secondResponse.getStatus());
        assertEquals(429, limitedResponse.getStatus());
        assertEquals("600", limitedResponse.getHeader("Retry-After"));
        assertTrue(limitedResponse.getContentAsString().contains("RATE_LIMITED"));
    }

    private MockHttpServletRequest request(String address) {
        MockHttpServletRequest request = new MockHttpServletRequest("POST", "/api/v1/public/quotations");
        request.setRemoteAddr(address);
        return request;
    }
}
