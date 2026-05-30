package com.example.project.service;

import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class GitHubModelsService {

    private final RestTemplate restTemplate;
    private final String apiUrl;
    private final String apiToken;
    private final String modelId;

    public GitHubModelsService(
        @Value("${github.models.url}") String apiUrl,
        @Value("${github.models.token}") String apiToken,
        @Value("${github.models.model}") String modelId
    ) {
        this.restTemplate = new RestTemplate();
        this.apiUrl = apiUrl;
        this.apiToken = apiToken;
        this.modelId = modelId;
    }

    /**
     * Envía los agregados al modelo y devuelve un resumen en lenguaje natural (máx 120 palabras).
     */
    public String generateSummary(Map<String, Object> aggregates) {
        // Construir el prompt con los datos
        String prompt = String.format(
            "Eres un analista de ventas de Oreo. " +
                "Genera un resumen breve y claro (máximo 120 palabras) en español para incluir en el cuerpo de un email. " +
                "NO pongas saludo ni firma ni despedida, SOLO el texto del resumen. " +
                "Incluye estas métricas: Total unidades vendidas: %d, Ingresos totales: $%.2f, " +
                "SKU más vendido: %s, Sucursal líder: %s. " +
                "No inventes información adicional.",
            aggregates.get("totalUnits"),
            aggregates.get("totalRevenue"),
            aggregates.get("topSku"),
            aggregates.get("topBranch")
        );

        // Preparar headers
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(apiToken);

        // Preparar body según el formato de la API de GitHub Models
        Map<String, Object> requestBody = Map.of(
            "model",
            modelId,
            "messages",
            List.of(
                Map.of(
                    "role",
                    "system",
                    "content",
                    "Eres un asistente útil que escribe resúmenes para correos."
                ),
                Map.of("role", "user", "content", prompt)
            ),
            "max_tokens",
            200,
            "temperature",
            0.7
        );

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(
            requestBody,
            headers
        );

        // Llamar a la API
        ResponseEntity<Map> response = restTemplate.postForEntity(
            apiUrl,
            entity,
            Map.class
        );

        // Extraer el texto generado de la respuesta
        Map<String, Object> body = response.getBody();
        if (body != null && body.containsKey("choices")) {
            List<Map<String, Object>> choices = (List<
                Map<String, Object>
            >) body.get("choices");
            if (!choices.isEmpty()) {
                Map<String, Object> message = (Map<String, Object>) choices
                    .get(0)
                    .get("message");
                if (message != null) {
                    return (String) message.get("content");
                }
            }
        }

        // Fallback si la respuesta no tiene el formato esperado
        return "No se pudo generar el resumen automático. Disculpe las molestias.";
    }
}
