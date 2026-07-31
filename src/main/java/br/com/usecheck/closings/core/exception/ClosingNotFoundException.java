package br.com.usecheck.closings.core.exception;

public class ClosingNotFoundException extends RuntimeException {
    public ClosingNotFoundException(Long id) {
        super("Closing not found with id: " + id);
    }

    public ClosingNotFoundException(Long companyId, String referenceMonth) {
        super("Closing not found for company " + companyId + " and reference month " + referenceMonth);
    }
}
