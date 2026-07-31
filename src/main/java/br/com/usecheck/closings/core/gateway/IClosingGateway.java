package br.com.usecheck.closings.core.gateway;

import br.com.usecheck.closings.core.domain.Closing;

import java.util.Optional;

public interface IClosingGateway {
    Closing save(Closing closing);
    Optional<Closing> findById(Long id);
    Optional<Closing> findByCompanyIdAndReferenceMonth(Long companyId, String referenceMonth);
    boolean existsByCompanyIdAndReferenceMonth(Long companyId, String referenceMonth);

    /**
     * Atomically recomputes the closing's status from its steps: IN_PROGRESS
     * while at least one step is still pending, COMPLETED once none are.
     * Implemented as conditional UPDATEs (not a load/mutate/save round-trip)
     * so concurrent completions of different steps of the same closing never
     * lose an update - the only synchronization is Postgres's row lock on
     * that single closing row, which does not affect other closings.
     */
    void updateStatusAfterStepCompletion(Long closingId);
}
