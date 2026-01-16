package com.siga.internshipflow.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.siga.internshipflow.dto.CandidatureRequest;
import com.siga.internshipflow.model.Candidature;
import com.siga.internshipflow.model.Candidature.StatutCandidature;
import com.siga.internshipflow.service.CandidatureService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CandidatureController.class)
class CandidatureControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private CandidatureService candidatureService;

    @Test
    @DisplayName("GET /candidatures retourne une liste vide")
    void listEmpty() throws Exception {
        Mockito.when(candidatureService.findAll()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/candidatures"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(0)));
    }

    @Test
    @DisplayName("POST /candidatures crée une candidature")
    void create() throws Exception {
        CandidatureRequest request = new CandidatureRequest(1L, "Sujet", "Desc");
        Candidature saved = new Candidature();
        saved.setId(1L);
        saved.setSujetPFE("Sujet");
        saved.setDescription("Desc");
        saved.setStatut(StatutCandidature.DEPOSEE);

        Mockito.when(candidatureService.create(Mockito.any())).thenReturn(saved);

        mockMvc.perform(post("/candidatures")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.sujetPFE").value("Sujet"));
    }
}





