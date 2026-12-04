package com.sample.calculator.operation.multiplication;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;

import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(MultiplicationController.class)
class MultiplicationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private MultiplicationService multiplicationService;

    @Test
    void returnsTheProductFromTheMultiplicationService() throws Exception {
        when(multiplicationService.multiply(sameNumber("2"), sameNumber("3"))).thenReturn(new BigDecimal("6"));

        mockMvc.perform(post("/operations/multiplication")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"left\":2,\"right\":3}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value(6));
    }

    @Test
    void rejectsARequestMissingAnOperand() throws Exception {
        mockMvc.perform(post("/operations/multiplication")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"left\":2}"))
                .andExpect(status().isBadRequest());
    }

    private static BigDecimal sameNumber(String value) {
        return argThat(operand -> operand != null && operand.compareTo(new BigDecimal(value)) == 0);
    }
}
