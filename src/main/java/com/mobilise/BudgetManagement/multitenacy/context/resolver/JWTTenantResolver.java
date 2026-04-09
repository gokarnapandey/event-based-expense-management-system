package com.mobilise.BudgetManagement.multitenacy.context.resolver;

import jakarta.servlet.http.HttpServletRequest;
// may be the parameter should be JWT token
public class JWTTenantResolver implements TenantResolver<HttpServletRequest>{

    // resolve the tenantID from the jwt  and

    @Override
    public String resolveTenantId(HttpServletRequest request) {
        return "";
    }
}
