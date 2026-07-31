package br.com.usecheck.closings.infra.entity;

import br.com.usecheck.closings.core.domain.TaxObligationScope;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor
@Table(name = "tax_obligations")
public class TaxObligationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, length = 150)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "scope", nullable = false, length = 20)
    private TaxObligationScope scope;

    public TaxObligationEntity(Long id, String name, TaxObligationScope scope) {
        this.id = id;
        this.name = name;
        this.scope = scope;
    }
}
