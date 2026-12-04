package com.sample.calculator.operation.division;

import com.sample.calculator.api.DivisionApi;
import com.sample.calculator.api.model.DivisionRequest;
import com.sample.calculator.api.model.DivisionResponse;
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

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Void> handleInvalidOperand(IllegalArgumentException exception) {
        return ResponseEntity.badRequest().build();
    }
}
