package br.com.usecheck.closings.core.exception;

public class ClosingAlreadyCompletedException extends RuntimeException {
    public ClosingAlreadyCompletedException(Long closingId) {
        super("Closing is already completed, cannot add new steps to it. Id: " + closingId);
    }
}
