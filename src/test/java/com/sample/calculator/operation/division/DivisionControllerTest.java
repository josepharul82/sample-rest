package com.sample.calculator.operation.division;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;

import static org.hamcrest.Matchers.containsString;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(DivisionController.class)
class DivisionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private DivisionService divisionService;

    @Test
    void returnsTheQuotientFromTheDivisionService() throws Exception {
        when(divisionService.divide(sameNumber("10"), sameNumber("4"))).thenReturn(new BigDecimal("2.5"));

        mockMvc.perform(post("/operations/division")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"left\":10,\"right\":4}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value(2.5));
    }

    @Test
    void rejectsARequestMissingAnOperand() throws Exception {
        mockMvc.perform(post("/operations/division")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"left\":10}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void answersBadRequestWithAMessageWhenDividingByZero() throws Exception {
        when(divisionService.divide(any(), any())).thenThrow(new DivisionByZeroException());

        mockMvc.perform(post("/operations/division")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"left\":5,\"right\":0}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.detail").value(containsString("zero")));
    }

    private static BigDecimal sameNumber(String value) {
        return argThat(operand -> operand != null && operand.compareTo(new BigDecimal(value)) == 0);
    }
}
