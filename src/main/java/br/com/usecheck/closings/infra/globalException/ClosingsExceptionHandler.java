package br.com.usecheck.closings.infra.globalException;

import br.com.usecheck.base.dto.ErrorResponseDTO;
import br.com.usecheck.closings.core.exception.ClosingAlreadyCompletedException;
import br.com.usecheck.closings.core.exception.ClosingNotFoundException;
import br.com.usecheck.closings.core.exception.ClosingStepNotFoundException;
import br.com.usecheck.closings.core.exception.ClosingTemplateNotFoundException;
import br.com.usecheck.closings.core.exception.CompanyNotExistException;
import br.com.usecheck.closings.core.exception.InactiveClosingTemplateException;
import br.com.usecheck.closings.core.exception.TaxObligationNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class ClosingsExceptionHandler {

    @ExceptionHandler({
            ClosingTemplateNotFoundException.class,
            ClosingNotFoundException.class,
            ClosingStepNotFoundException.class,
            TaxObligationNotFoundException.class,
            CompanyNotExistException.class
    })
    public ResponseEntity<ErrorResponseDTO> handleNotFound(RuntimeException exception) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                new ErrorResponseDTO(HttpStatus.NOT_FOUND.value(), "NOT_FOUND", exception.getMessage(), LocalDateTime.now())
        );
    }

    @ExceptionHandler({
            InactiveClosingTemplateException.class,
            ClosingAlreadyCompletedException.class
    })
    public ResponseEntity<ErrorResponseDTO> handleConflict(RuntimeException exception) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(
                new ErrorResponseDTO(HttpStatus.CONFLICT.value(), "CONFLICT", exception.getMessage(), LocalDateTime.now())
        );
    }
}
