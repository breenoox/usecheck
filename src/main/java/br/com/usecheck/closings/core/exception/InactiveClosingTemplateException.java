package br.com.usecheck.closings.core.exception;

public class InactiveClosingTemplateException extends RuntimeException {
    public InactiveClosingTemplateException(Long id) {
        super("Closing template is inactive, cannot generate a closing from it. Id: " + id);
    }
}
