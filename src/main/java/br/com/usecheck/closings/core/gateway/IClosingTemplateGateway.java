package br.com.usecheck.closings.core.gateway;

import br.com.usecheck.closings.core.domain.ClosingTemplate;
import br.com.usecheck.common.dto.PaginatedResponseDTO;

import java.util.Optional;

public interface IClosingTemplateGateway {
    ClosingTemplate save(ClosingTemplate closingTemplate);
    Optional<ClosingTemplate> findById(Long id);
    PaginatedResponseDTO<ClosingTemplate> findAll(int page, int size);
}
