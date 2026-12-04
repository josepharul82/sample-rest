package com.sample.calculator.operation.division;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(DivisionController.class)
@Import(DivisionServiceImpl.class)
class DivisionControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void returnsTheResult() throws Exception {
        mockMvc.perform(post("/operations/division")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"left\":7.5,\"right\":2}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value(3.75));
    }

    @Test
    void rejectsAMissingOperand() throws Exception {
        mockMvc.perform(post("/operations/division")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"left\":7.5}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void rejectsAZeroDivisor() throws Exception {
        mockMvc.perform(post("/operations/division")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"left\":7.5,\"right\":0.0}"))
                .andExpect(status().isBadRequest());
    }
}
