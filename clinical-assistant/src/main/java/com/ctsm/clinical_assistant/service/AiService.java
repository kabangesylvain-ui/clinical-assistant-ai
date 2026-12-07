package com.ctsm.clinical_assistant.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.MediaType;
import org.springframework.http.client.MultipartBodyBuilder;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.multipart.MultipartFile;

@Service
public class AiService {

    private final WebClient webClient;
    private final ObjectMapper objectMapper;

    public AiService() {
        this.webClient = WebClient.create("http://localhost:8000");
        this.objectMapper = new ObjectMapper();
    }

    // 1. Extraire le texte brut du PDF via Python
    public String parsePdfWithAi(MultipartFile file) {
        try {
            MultipartBodyBuilder builder = new MultipartBodyBuilder();
            builder.part("file", new ByteArrayResource(file.getBytes()) {
                @Override
                public String getFilename() {
                    return file.getOriginalFilename();
                }
            });

            return webClient.post()
                    .uri("/parse-pdf")
                    .contentType(MediaType.MULTIPART_FORM_DATA)
                    .body(BodyInserters.fromMultipartData(builder.build()))
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de l'appel au service IA (parse-pdf) : " + e.getMessage());
        }
    }

    // 2. Extraire les informations structurées (titre, phase, indication) via le LLM
    public JsonNode extractInfoWithAi(String text) {
        try {
            // On récupère la réponse sous forme de String
            String response = webClient.post()
                    .uri(uriBuilder -> uriBuilder
                            .path("/extract-info")
                            .queryParam("text", text)
                            .build())
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();

            // On parse le String en JsonNode manuellement
            return objectMapper.readTree(response);
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de l'appel au service IA (extract-info) : " + e.getMessage());
        }
    }
}