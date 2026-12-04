package com.sample.calculator.operation.subtraction;

import com.sample.calculator.api.SubtractionApi;
import com.sample.calculator.api.model.SubtractionRequest;
import com.sample.calculator.api.model.SubtractionResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SubtractionController implements SubtractionApi {
    private final SubtractionService service;

    public SubtractionController(SubtractionService service) {
        this.service = service;
    }

    @Override
    public ResponseEntity<SubtractionResponse> subtract(SubtractionRequest request) {
        return ResponseEntity.ok(new SubtractionResponse(service.subtract(request.getLeft(), request.getRight())));
    }
}
