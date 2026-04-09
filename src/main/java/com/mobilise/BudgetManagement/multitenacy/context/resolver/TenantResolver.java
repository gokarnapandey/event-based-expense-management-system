package com.mobilise.BudgetManagement.multitenacy.context.resolver;

import javax.validation.constraints.NotNull;

@FunctionalInterface
public interface TenantResolver<T>{
    String resolveTenantId(@NotNull T object);
}
