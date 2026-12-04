package com.sample.calculator.operation.division;

import com.sample.calculator.api.DivisionApi;
import com.sample.calculator.api.model.DivisionRequest;
import com.sample.calculator.api.model.DivisionResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
public class DivisionController implements DivisionApi {

    private final DivisionService divisionService;

    public DivisionController(DivisionService divisionService) {
        this.divisionService = divisionService;
    }

    @Override
    public ResponseEntity<DivisionResponse> divide(DivisionRequest divisionRequest) {
        BigDecimal result = divisionService.divide(divisionRequest.getLeft(), divisionRequest.getRight());
        return ResponseEntity.ok(new DivisionResponse(result));
    }

    /**
     * A zero divisor is a client error: answer 400 with a problem details body
     * instead of letting the exception become a 500.
     */
    @ExceptionHandler(DivisionByZeroException.class)
    public ResponseEntity<ProblemDetail> handleDivisionByZero(DivisionByZeroException exception) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, exception.getMessage());
        problem.setTitle("Division by zero");
        return ResponseEntity.badRequest().body(problem);
    }
}
