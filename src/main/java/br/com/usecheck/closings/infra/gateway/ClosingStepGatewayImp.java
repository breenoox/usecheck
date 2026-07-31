package br.com.usecheck.closings.infra.gateway;

import br.com.usecheck.closings.core.domain.ClosingStep;
import br.com.usecheck.closings.core.exception.ClosingNotFoundException;
import br.com.usecheck.closings.core.gateway.IClosingStepGateway;
import br.com.usecheck.closings.infra.entity.ClosingEntity;
import br.com.usecheck.closings.infra.entity.ClosingStepEntity;
import br.com.usecheck.closings.infra.mapper.ClosingStepMapper;
import br.com.usecheck.closings.infra.repository.ClosingJpaRepository;
import br.com.usecheck.closings.infra.repository.ClosingStepJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class ClosingStepGatewayImp implements IClosingStepGateway {

    private final ClosingStepJpaRepository closingStepJpaRepository;
    private final ClosingJpaRepository closingJpaRepository;

    public ClosingStepGatewayImp(
            ClosingStepJpaRepository closingStepJpaRepository,
            ClosingJpaRepository closingJpaRepository
    ) {
        this.closingStepJpaRepository = closingStepJpaRepository;
        this.closingJpaRepository = closingJpaRepository;
    }

    @Override
    public ClosingStep save(ClosingStep closingStep) {
        ClosingEntity closingEntity = findClosingEntity(closingStep.getClosingId());
        ClosingStepEntity closingStepEntity = ClosingStepMapper.toEntity(closingStep, closingEntity);
        return ClosingStepMapper.toDomain(closingStepJpaRepository.save(closingStepEntity));
    }

    @Override
    public List<ClosingStep> saveAll(List<ClosingStep> closingSteps) {
        if (closingSteps.isEmpty()) {
            return List.of();
        }

        ClosingEntity closingEntity = findClosingEntity(closingSteps.get(0).getClosingId());
        List<ClosingStepEntity> closingStepEntities = closingSteps.stream()
                .map(closingStep -> ClosingStepMapper.toEntity(closingStep, closingEntity))
                .toList();

        return closingStepJpaRepository.saveAll(closingStepEntities).stream()
                .map(ClosingStepMapper::toDomain)
                .toList();
    }

    @Override
    public Optional<ClosingStep> findById(Long id) {
        return closingStepJpaRepository.findById(id).map(ClosingStepMapper::toDomain);
    }

    @Override
    public List<ClosingStep> findByClosingId(Long closingId) {
        return closingStepJpaRepository.findByClosing_Id(closingId).stream()
                .map(ClosingStepMapper::toDomain)
                .toList();
    }

    private ClosingEntity findClosingEntity(Long closingId) {
        return closingJpaRepository.findById(closingId)
                .orElseThrow(() -> new ClosingNotFoundException(closingId));
    }
}
