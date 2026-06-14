package com.truong.tenant_branch_service.configuration;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Configuration
public class FeignClientInterceptor implements RequestInterceptor {

    @Value("${services.internal-token:${AUTH_INTERNAL_TOKEN:dev-internal-token}}")
    private String internalToken;

    @Override
    public void apply(RequestTemplate template) {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attributes != null) {
            HttpServletRequest request = attributes.getRequest();
            copyHeader(request, template, "Authorization");
            copyHeader(request, template, "X-User-Id");
            copyHeader(request, template, "X-User-Role");
            copyHeader(request, template, "X-Tenant-Id");
            copyHeader(request, template, "X-Branch-Id");
            copyHeader(request, template, "X-Permissions");
        }

        if (template.path() != null && template.path().startsWith("/internal/")) {
            template.header("X-Internal-Token", internalToken);
        }
    }

    private void copyHeader(HttpServletRequest request, RequestTemplate template, String headerName) {
        String value = request.getHeader(headerName);
        if (value != null && !value.isBlank()) {
            template.header(headerName, value);
        }
    }
}
