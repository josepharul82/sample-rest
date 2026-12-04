package com.sample.calculator.operation.subtraction;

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

@WebMvcTest(SubtractionController.class)
class SubtractionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private SubtractionService subtractionService;

    @Test
    void returnsTheDifferenceFromTheSubtractionService() throws Exception {
        when(subtractionService.subtract(sameNumber("5"), sameNumber("3"))).thenReturn(new BigDecimal("2"));

        mockMvc.perform(post("/operations/subtraction")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"left\":5,\"right\":3}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value(2));
    }

    @Test
    void rejectsARequestMissingAnOperand() throws Exception {
        mockMvc.perform(post("/operations/subtraction")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"left\":5}"))
                .andExpect(status().isBadRequest());
    }

    private static BigDecimal sameNumber(String value) {
        return argThat(operand -> operand != null && operand.compareTo(new BigDecimal(value)) == 0);
    }
}
