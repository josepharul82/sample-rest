package com.sample.calculator.operation.subtraction;

import com.sample.calculator.api.SubtractionApi;
import com.sample.calculator.api.model.SubtractionRequest;
import com.sample.calculator.api.model.SubtractionResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
public class SubtractionController implements SubtractionApi {

    private final SubtractionService subtractionService;

    public SubtractionController(SubtractionService subtractionService) {
        this.subtractionService = subtractionService;
    }

    @Override
    public ResponseEntity<SubtractionResponse> subtract(SubtractionRequest subtractionRequest) {
        BigDecimal result = subtractionService.subtract(subtractionRequest.getLeft(), subtractionRequest.getRight());
        return ResponseEntity.ok(new SubtractionResponse(result));
    }
}
