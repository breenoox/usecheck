package br.com.usecheck.closings.core.exception;

public class TaxObligationNotFoundException extends RuntimeException {
    public TaxObligationNotFoundException(Long id) {
        super("Tax obligation not found with id: " + id);
    }
}
