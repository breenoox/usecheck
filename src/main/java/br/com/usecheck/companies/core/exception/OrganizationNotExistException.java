package br.com.usecheck.companies.core.exception;

public class OrganizationNotExistException extends RuntimeException {
    public OrganizationNotExistException(Long id) {
        super("Organization not found with id: " + id);
    }
}
