package com.example.project.service;

import com.example.project.service.SalesAggregates;
import java.util.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class GitHubModelsService {

    @Value("${github.models.url}")
    private String apiUrl;

    @Value("${github.model.id}")
    private String modelId;

    @Value("${GITHUB_TOKEN}")
    private String githubToken;

    private final RestTemplate restTemplate = new RestTemplate();

    public String generateSummary(SalesAggregates aggregates) {
        String prompt = String.format(
            """
            Eres un analista de datos experto. Con estos datos de ventas de Oreo:
            - Período: %s a %s
            - Sucursal: %s
            - Unidades totales: %d
            - Revenue total: $%.2f
            - SKU más vendido: %s
            - Sucursal con más ventas: %s

            Genera un resumen ejecutivo de MÁXIMO 120 palabras en español,
            claro y accionable para un gerente. No inventes datos.
            """,
            aggregates.getFrom(),
            aggregates.getTo(),
            aggregates.getBranchFilter() != null
                ? aggregates.getBranchFilter()
                : "Todas",
            aggregates.getTotalUnits(),
            aggregates.getTotalRevenue().doubleValue(),
            aggregates.getTopSku(),
            aggregates.getTopBranch()
        );

        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("model", modelId);
        requestBody.put(
            "messages",
            List.of(
                Map.of(
                    "role",
                    "system",
                    "content",
                    "Eres un analista que escribe resúmenes breves para emails corporativos."
                ),
                Map.of("role", "user", "content", prompt)
            )
        );
        requestBody.put("max_tokens", 200);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(githubToken);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(
            requestBody,
            headers
        );

        try {
            ResponseEntity<Map> response = restTemplate.postForEntity(
                apiUrl,
                entity,
                Map.class
            );
            if (
                response.getStatusCode() == HttpStatus.OK &&
                response.getBody() != null
            ) {
                List<Map<String, Object>> choices = (List<
                    Map<String, Object>
                >) response.getBody().get("choices");
                if (choices != null && !choices.isEmpty()) {
                    Map<String, Object> message = (Map<String, Object>) choices
                        .get(0)
                        .get("message");
                    return (String) message.get("content");
                }
            }
            return "Error al generar resumen: respuesta inesperada del LLM";
        } catch (Exception e) {
            // En producción, registrar el error. Para el hackathon, fallback:
            return String.format(
                "📊 Resumen automático (fallback): %d unidades vendidas entre %s-%s. SKU top: %s. Revenue: $%.2f",
                aggregates.getTotalUnits(),
                aggregates.getFrom(),
                aggregates.getTo(),
                aggregates.getTopSku(),
                aggregates.getTotalRevenue().doubleValue()
            );
        }
    }
}
