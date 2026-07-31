package br.com.usecheck.closings.infra.gateway;

import br.com.usecheck.closings.core.dto.ClosingTemplateStepWithObligationDTO;
import br.com.usecheck.closings.core.exception.ClosingTemplateNotFoundException;
import br.com.usecheck.closings.core.exception.TaxObligationNotFoundException;
import br.com.usecheck.closings.core.gateway.IClosingTemplateStepGateway;
import br.com.usecheck.closings.infra.entity.ClosingTemplateEntity;
import br.com.usecheck.closings.infra.entity.ClosingTemplateStepEntity;
import br.com.usecheck.closings.infra.entity.TaxObligationEntity;
import br.com.usecheck.closings.infra.mapper.ClosingTemplateStepMapper;
import br.com.usecheck.closings.infra.repository.ClosingTemplateJpaRepository;
import br.com.usecheck.closings.infra.repository.ClosingTemplateStepJpaRepository;
import br.com.usecheck.closings.infra.repository.TaxObligationJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ClosingTemplateStepGatewayImp implements IClosingTemplateStepGateway {

    private final ClosingTemplateStepJpaRepository closingTemplateStepJpaRepository;
    private final ClosingTemplateJpaRepository closingTemplateJpaRepository;
    private final TaxObligationJpaRepository taxObligationJpaRepository;

    public ClosingTemplateStepGatewayImp(
            ClosingTemplateStepJpaRepository closingTemplateStepJpaRepository,
            ClosingTemplateJpaRepository closingTemplateJpaRepository,
            TaxObligationJpaRepository taxObligationJpaRepository
    ) {
        this.closingTemplateStepJpaRepository = closingTemplateStepJpaRepository;
        this.closingTemplateJpaRepository = closingTemplateJpaRepository;
        this.taxObligationJpaRepository = taxObligationJpaRepository;
    }

    @Override
    public ClosingTemplateStepWithObligationDTO add(Long closingTemplateId, Long taxObligationId, int priority) {
        ClosingTemplateEntity closingTemplateEntity = closingTemplateJpaRepository.findById(closingTemplateId)
                .orElseThrow(() -> new ClosingTemplateNotFoundException(closingTemplateId));

        TaxObligationEntity taxObligationEntity = taxObligationJpaRepository.findById(taxObligationId)
                .orElseThrow(() -> new TaxObligationNotFoundException(taxObligationId));

        ClosingTemplateStepEntity entity = new ClosingTemplateStepEntity(null, closingTemplateEntity, taxObligationEntity, priority);
        return ClosingTemplateStepMapper.toClosingTemplateStepWithObligationDTO(closingTemplateStepJpaRepository.save(entity));
    }

    @Override
    public List<ClosingTemplateStepWithObligationDTO> listWithObligationByClosingTemplateId(Long closingTemplateId) {
        return closingTemplateStepJpaRepository.findWithObligationByClosingTemplateId(closingTemplateId).stream()
                .map(ClosingTemplateStepMapper::toClosingTemplateStepWithObligationDTO)
                .toList();
    }
}
