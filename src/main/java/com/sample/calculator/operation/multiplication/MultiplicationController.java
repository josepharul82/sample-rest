package com.sample.calculator.operation.multiplication;

import com.sample.calculator.api.MultiplicationApi;
import com.sample.calculator.api.model.MultiplicationRequest;
import com.sample.calculator.api.model.MultiplicationResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
public class MultiplicationController implements MultiplicationApi {

    private final MultiplicationService multiplicationService;

    public MultiplicationController(MultiplicationService multiplicationService) {
        this.multiplicationService = multiplicationService;
    }

    @Override
    public ResponseEntity<MultiplicationResponse> multiply(MultiplicationRequest multiplicationRequest) {
        BigDecimal result = multiplicationService.multiply(
                multiplicationRequest.getLeft(), multiplicationRequest.getRight());
        return ResponseEntity.ok(new MultiplicationResponse(result));
    }
}
