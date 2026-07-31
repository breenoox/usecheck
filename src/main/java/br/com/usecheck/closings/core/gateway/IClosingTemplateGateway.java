package br.com.usecheck.closings.core.gateway;

import br.com.usecheck.closings.core.domain.ClosingTemplate;

import java.util.Optional;

public interface IClosingTemplateGateway {
    ClosingTemplate save(ClosingTemplate closingTemplate);
    Optional<ClosingTemplate> findById(Long id);
}
