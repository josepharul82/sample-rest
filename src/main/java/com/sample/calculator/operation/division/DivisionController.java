package com.sample.calculator.operation.division;

import com.sample.calculator.api.DivisionApi;
import com.sample.calculator.api.model.DivisionRequest;
import com.sample.calculator.api.model.DivisionResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class DivisionController implements DivisionApi {
    private final DivisionService service;

    public DivisionController(DivisionService service) {
        this.service = service;
    }

    @Override
    public ResponseEntity<DivisionResponse> divide(DivisionRequest request) {
        try {
            return ResponseEntity.ok(new DivisionResponse(service.divide(request.getLeft(), request.getRight())));
        } catch (ArithmeticException exception) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, exception.getMessage(), exception);
        }
    }
}
