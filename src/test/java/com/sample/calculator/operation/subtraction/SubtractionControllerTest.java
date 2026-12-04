package com.sample.calculator.operation.subtraction;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(SubtractionController.class)
@Import(SubtractionServiceImpl.class)
class SubtractionControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void returnsTheResult() throws Exception {
        mockMvc.perform(post("/operations/subtraction")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"left\":10.5,\"right\":3.25}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value(7.25));
    }

    @Test
    void rejectsAMissingOperand() throws Exception {
        mockMvc.perform(post("/operations/subtraction")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"left\":10.5}"))
                .andExpect(status().isBadRequest());
    }
}
