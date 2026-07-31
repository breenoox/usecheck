package br.com.usecheck.closings.core.exception;

public class ClosingStepNotFoundException extends RuntimeException {
    public ClosingStepNotFoundException(Long id) {
        super("Closing step not found with id: " + id);
    }
}
