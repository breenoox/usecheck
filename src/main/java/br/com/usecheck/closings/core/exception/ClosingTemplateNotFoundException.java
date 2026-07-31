package br.com.usecheck.closings.core.exception;

public class ClosingTemplateNotFoundException extends RuntimeException {
    public ClosingTemplateNotFoundException(Long id) {
        super("Closing template not found with id: " + id);
    }
}
