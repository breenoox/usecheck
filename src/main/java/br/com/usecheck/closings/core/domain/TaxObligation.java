package br.com.usecheck.closings.core.domain;

import java.util.Objects;

public class TaxObligation {
    private final Long id;
    private final String name;
    private final TaxObligationScope scope;

    private TaxObligation(Long id, String name, TaxObligationScope scope) {
        this.id = id;
        this.name = Objects.requireNonNull(name, "Name cannot be null");
        this.scope = Objects.requireNonNull(scope, "Scope cannot be null");
    }

    public static TaxObligation toRestore(Long id, String name, TaxObligationScope scope) {
        return new TaxObligation(id, name, scope);
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public TaxObligationScope getScope() {
        return scope;
    }
}
