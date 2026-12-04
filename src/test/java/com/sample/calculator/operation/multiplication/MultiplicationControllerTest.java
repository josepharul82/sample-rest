package com.sample.calculator.operation.multiplication;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(MultiplicationController.class)
@Import(MultiplicationServiceImpl.class)
class MultiplicationControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void returnsTheResult() throws Exception {
        mockMvc.perform(post("/operations/multiplication")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"left\":-2.5,\"right\":4}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value(-10));
    }

    @Test
    void rejectsAMissingOperand() throws Exception {
        mockMvc.perform(post("/operations/multiplication")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"left\":-2.5}"))
                .andExpect(status().isBadRequest());
    }
}
