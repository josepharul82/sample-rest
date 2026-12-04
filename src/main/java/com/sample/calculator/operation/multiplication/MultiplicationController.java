package com.sample.calculator.operation.multiplication;

import com.sample.calculator.api.MultiplicationApi;
import com.sample.calculator.api.model.MultiplicationRequest;
import com.sample.calculator.api.model.MultiplicationResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MultiplicationController implements MultiplicationApi {
    private final MultiplicationService service;

    public MultiplicationController(MultiplicationService service) {
        this.service = service;
    }

    @Override
    public ResponseEntity<MultiplicationResponse> multiply(MultiplicationRequest request) {
        return ResponseEntity.ok(new MultiplicationResponse(service.multiply(request.getLeft(), request.getRight())));
    }
}
