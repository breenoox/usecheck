package br.com.usecheck.closings.infra.scheduler;

import br.com.usecheck.closings.core.dto.CompanyClosingTemplateDTO;
import br.com.usecheck.closings.core.usecase.GenerateClosingUseCase;
import br.com.usecheck.closings.core.usecase.ListCompaniesWithActiveClosingTemplateUseCase;
import org.jobrunr.jobs.annotations.Recurring;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Component
public class ClosingScheduler {

    private static final Logger log = LoggerFactory.getLogger(ClosingScheduler.class);
    private static final DateTimeFormatter REFERENCE_MONTH_FORMATTER = DateTimeFormatter.ofPattern("MM/yyyy");

    private final ListCompaniesWithActiveClosingTemplateUseCase listCompaniesUseCase;
    private final GenerateClosingUseCase generateClosingUseCase;

    public ClosingScheduler(
            ListCompaniesWithActiveClosingTemplateUseCase listCompaniesUseCase,
            GenerateClosingUseCase generateClosingUseCase
    ) {
        this.listCompaniesUseCase = listCompaniesUseCase;
        this.generateClosingUseCase = generateClosingUseCase;
    }

    @Recurring(id = "generate-monthly-closings", cron = "0 0 2 1 * *", zoneId = "America/Sao_Paulo")
    public void generateMonthlyClosings() {
        String referenceMonth = YearMonth.now().format(REFERENCE_MONTH_FORMATTER);
        log.info("Starting monthly closing generation for reference month {}", referenceMonth);

        List<CompanyClosingTemplateDTO> companies = listCompaniesUseCase.execute();

        for (CompanyClosingTemplateDTO company : companies) {
            try {
                generateClosingUseCase.execute(company.companyId(), company.closingTemplateId(), referenceMonth);
            } catch (Exception e) {
                log.error(
                        "Failed to generate closing for company {} on reference month {}: {}",
                        company.companyId(), referenceMonth, e.getMessage(), e
                );
            }
        }

        log.info("Finished monthly closing generation for reference month {}. Companies processed: {}",
                referenceMonth, companies.size());
    }
}
