package br.com.usecheck.companies.core.gateway;

import br.com.usecheck.common.dto.PaginatedResponseDTO;
import br.com.usecheck.companies.core.domain.Company;

import java.util.Optional;

public interface ICompanyGateway {
    Company save(Company company);
    Company update(Company company);
    Optional<Company> findCompanyById(Long id);
    PaginatedResponseDTO<Company> findAllCompanies(int start, int limit);
    boolean existByCnpj(String cnpj);
    void deleteById(Long id);
}
