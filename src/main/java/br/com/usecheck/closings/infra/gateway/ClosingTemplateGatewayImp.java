package br.com.usecheck.closings.infra.gateway;

import br.com.usecheck.closings.core.domain.ClosingTemplate;
import br.com.usecheck.closings.core.gateway.IClosingTemplateGateway;
import br.com.usecheck.closings.infra.entity.ClosingTemplateEntity;
import br.com.usecheck.closings.infra.mapper.ClosingTemplateMapper;
import br.com.usecheck.closings.infra.repository.ClosingTemplateJpaRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class ClosingTemplateGatewayImp implements IClosingTemplateGateway {

    private final ClosingTemplateJpaRepository closingTemplateJpaRepository;

    public ClosingTemplateGatewayImp(ClosingTemplateJpaRepository closingTemplateJpaRepository) {
        this.closingTemplateJpaRepository = closingTemplateJpaRepository;
    }

    @Override
    public ClosingTemplate save(ClosingTemplate closingTemplate) {
        ClosingTemplateEntity entity = ClosingTemplateMapper.toEntity(closingTemplate);
        return ClosingTemplateMapper.toDomain(closingTemplateJpaRepository.save(entity));
    }

    @Override
    public Optional<ClosingTemplate> findById(Long id) {
        return closingTemplateJpaRepository.findById(id).map(ClosingTemplateMapper::toDomain);
    }
}
