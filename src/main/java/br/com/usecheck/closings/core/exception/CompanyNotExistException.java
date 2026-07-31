package br.com.usecheck.closings.core.exception;

public class CompanyNotExistException extends RuntimeException {
    public CompanyNotExistException(Long id) {
        super("Company not found with id: " + id);
    }
}
