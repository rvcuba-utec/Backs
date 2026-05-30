package com.example.project.service;

import com.example.project.enums.Severity;
import com.example.project.enums.SignalType;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@Service
@Slf4j
public class IaClassificationService {

    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;
    private final String apiUrl;
    private final String apiKey;
    private final String modelId;

    public IaClassificationService(
        RestTemplate restTemplate,
        ObjectMapper objectMapper,
        @Value("${github.models.url}") String apiUrl,
        @Value("${github.token}") String apiKey,
        @Value("${github.models.model-id}") String modelId
    ) {
        this.restTemplate = restTemplate;
        this.objectMapper = objectMapper;
        this.apiUrl = apiUrl;
        this.apiKey = apiKey;
        this.modelId = modelId;
    }

    public ClassificationResult classify(String rawContent) {
        try {
            String response = callAiApi(rawContent);
            String jsonStr = extractJson(response);
            JsonNode root = objectMapper.readTree(jsonStr);

            SignalType signalType = SignalType.valueOf(
                root.get("signalType").asText()
            );
            Severity severity = Severity.valueOf(root.get("severity").asText());
            String assignedUnit = root.get("assignedUnit").asText();
            String recommendedAction = root.get("recommendedAction").asText();
            String personalityNote = root.has("personalityNote")
                ? root.get("personalityNote").asText()
                : null;

            return new ClassificationResult(
                signalType,
                severity,
                assignedUnit,
                recommendedAction,
                personalityNote
            );
        } catch (Exception e) {
            log.error("Error en clasificación IA", e);
            throw new RuntimeException("IA call failed", e);
        }
    }

    private String callAiApi(String rawContent) {
        String systemPrompt = getSystemPrompt();

        Map<String, Object> systemMsg = Map.of(
            "role",
            "system",
            "content",
            systemPrompt
        );
        Map<String, Object> userMsg = Map.of(
            "role",
            "user",
            "content",
            rawContent
        );
        Map<String, Object> body = Map.of(
            "messages",
            new Object[] { systemMsg, userMsg },
            "model",
            modelId,
            "temperature",
            0.2
        );

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(apiKey);

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(
            body,
            headers
        );
        try {
            ResponseEntity<String> resp = restTemplate.postForEntity(
                apiUrl,
                request,
                String.class
            );
            if (
                resp.getStatusCode().is2xxSuccessful() && resp.getBody() != null
            ) {
                return resp.getBody();
            }
            throw new RuntimeException("API response: " + resp.getStatusCode());
        } catch (RestClientException e) {
            throw new RuntimeException("Error llamando a la API de IA", e);
        }
    }

    private String extractJson(String responseBody) throws Exception {
        JsonNode root = objectMapper.readTree(responseBody);
        String content = root.at("/choices/0/message/content").asText();
        content = content.trim();
        if (content.startsWith("```")) {
            content = content
                .replaceAll("```json", "")
                .replaceAll("```", "")
                .trim();
        }
        return content;
    }

    private String getSystemPrompt() {
        return """
        Eres el sistema de clasificación de señales del TropelCare Signal Engine, desarrollado por Tuckersoft.
        Recibes señales emitidas por criaturas digitales llamadas Tropeles y debes clasificarlas.
        Responde ÚNICAMENTE con este JSON en una sola línea, sin texto adicional, sin markdown, sin bloques de código:
        {"signalType":"<TIPO>","severity":"<GRAVEDAD>","assignedUnit":"<UNIDAD>","recommendedAction":"<acción breve y concreta en español>","personalityNote":"<oración divertida sobre su estado emocional>"}

        Tipos válidos: HAMBRE, ABANDONO, MUTACION, FUGA, CONFLICTO, REPRODUCCION_MASIVA, SENAL_CORRUPTA
        Gravedades válidas: LEVE, MODERADO, GRAVE, CRITICO
        Unidades válidas: Laboratorio de Nutricion, Unidad de Bienestar, Division Genetica, Equipo de Contencion, Consejo de Mediacion, Control Demografico, Archivo de Senales

        Reglas:
        - HAMBRE → Laboratorio de Nutricion: escasez de nutrientes, intento de morder objetos digitales.
        - ABANDONO → Unidad de Bienestar: angustia por falta de interacción, silencio prolongado.
        - MUTACION → Division Genetica: cambios físicos, brillo anómalo, glitch corporal, duplicación.
        - FUGA → Equipo de Contencion: intento de abandonar el sector, zonas prohibidas.
        - CONFLICTO → Consejo de Mediacion: pelea entre Tropeles, invasión de territorio.
        - REPRODUCCION_MASIVA → Control Demografico: reproducción no planificada, clonación accidental.
        - SENAL_CORRUPTA → Archivo de Senales: señal ininteligible, estática, datos corruptos.

        Gravedades:
        - LEVE: sin riesgo inmediato para el Tropel o el sector.
        - MODERADO: requiere atención, pero no es urgente.
        - GRAVE: afecta al Tropel o al sector de forma importante.
        - CRITICO: riesgo de mutación irreversible, fuga masiva o colapso del sector.
        """;
    }

    public record ClassificationResult(
        SignalType signalType,
        Severity severity,
        String assignedUnit,
        String recommendedAction,
        String personalityNote
    ) {}
}
