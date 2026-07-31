package br.com.usecheck.closings.infra.gateway;

import br.com.usecheck.closings.core.domain.Closing;
import br.com.usecheck.closings.core.domain.ClosingStatus;
import br.com.usecheck.closings.core.gateway.IClosingGateway;
import br.com.usecheck.closings.infra.entity.ClosingEntity;
import br.com.usecheck.closings.infra.mapper.ClosingMapper;
import br.com.usecheck.closings.infra.repository.ClosingJpaRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class ClosingGatewayImp implements IClosingGateway {

    private final ClosingJpaRepository closingJpaRepository;

    public ClosingGatewayImp(ClosingJpaRepository closingJpaRepository) {
        this.closingJpaRepository = closingJpaRepository;
    }

    @Override
    public Closing save(Closing closing) {
        ClosingEntity closingEntity = ClosingMapper.toEntity(closing);
        ClosingEntity savedClosingEntity = closingJpaRepository.save(closingEntity);
        return ClosingMapper.toDomain(savedClosingEntity);
    }

    @Override
    public Optional<Closing> findById(Long id) {
        return closingJpaRepository.findById(id).map(ClosingMapper::toDomain);
    }

    @Override
    public Optional<Closing> findByCompanyIdAndReferenceMonth(Long companyId, String referenceMonth) {
        return closingJpaRepository.findByCompanyIdAndReferenceMonth(companyId, referenceMonth).map(ClosingMapper::toDomain);
    }

    @Override
    public boolean existsByCompanyIdAndReferenceMonth(Long companyId, String referenceMonth) {
        return closingJpaRepository.existsByCompanyIdAndReferenceMonth(companyId, referenceMonth);
    }

    @Override
    public void updateStatusAfterStepCompletion(Long closingId) {
        closingJpaRepository.markInProgress(closingId, ClosingStatus.PENDING, ClosingStatus.IN_PROGRESS);
        closingJpaRepository.completeIfAllStepsCompleted(closingId, ClosingStatus.COMPLETED);
    }
}
