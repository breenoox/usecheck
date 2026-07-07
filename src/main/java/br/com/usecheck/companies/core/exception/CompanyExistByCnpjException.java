package br.com.usecheck.companies.core.exception;

public class CompanyExistByCnpjException extends RuntimeException {
    public CompanyExistByCnpjException(String cnpj) {
        super("Company already exists with CNPJ: " + cnpj);
    }
}
