package br.com.usecheck.closings.infra.repository;

import br.com.usecheck.closings.core.domain.ClosingStatus;
import br.com.usecheck.closings.infra.entity.ClosingEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface ClosingJpaRepository extends JpaRepository<ClosingEntity, Long> {

    Optional<ClosingEntity> findByCompanyIdAndReferenceMonth(Long companyId, String referenceMonth);

    boolean existsByCompanyIdAndReferenceMonth(Long companyId, String referenceMonth);

    /**
     * Moves a closing out of PENDING as soon as its first step is touched.
     * A no-op (0 rows affected) once it has already left that state.
     */
    @Modifying
    @Query("UPDATE ClosingEntity c SET c.status = :inProgress WHERE c.id = :closingId AND c.status = :pending")
    int markInProgress(
            @Param("closingId") Long closingId,
            @Param("pending") ClosingStatus pending,
            @Param("inProgress") ClosingStatus inProgress
    );

    /**
     * Atomically completes a closing only if none of its steps are pending
     * anymore. The WHERE/NOT EXISTS predicate is evaluated by Postgres under
     * the row lock this UPDATE takes on the closing row, so two concurrent
     * step completions for the same closing can never both "miss" seeing
     * each other's change (no lost update), while closings for other
     * companies/months are never touched by that lock.
     */
    @Modifying
    @Query("UPDATE ClosingEntity c SET c.status = :completed " +
            "WHERE c.id = :closingId AND c.status <> :completed " +
            "AND NOT EXISTS (SELECT 1 FROM ClosingStepEntity s WHERE s.closing.id = :closingId AND s.completed = false)")
    int completeIfAllStepsCompleted(@Param("closingId") Long closingId, @Param("completed") ClosingStatus completed);
}
