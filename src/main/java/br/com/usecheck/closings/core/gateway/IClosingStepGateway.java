package br.com.usecheck.closings.core.gateway;

import br.com.usecheck.closings.core.domain.ClosingStep;

import java.util.List;
import java.util.Optional;

public interface IClosingStepGateway {
    ClosingStep save(ClosingStep closingStep);
    List<ClosingStep> saveAll(List<ClosingStep> closingSteps);
    Optional<ClosingStep> findById(Long id);
    List<ClosingStep> findByClosingId(Long closingId);
}
