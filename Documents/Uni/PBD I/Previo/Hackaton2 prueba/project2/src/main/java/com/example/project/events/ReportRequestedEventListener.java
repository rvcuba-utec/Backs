package com.example.project.events;

import com.example.project.service.EmailService;
import com.example.project.service.GitHubModelsService;
import com.example.project.service.SalesAggregationService;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
public class ReportRequestedEventListener {

    @Autowired
    private SalesAggregationService aggregationService;

    @Autowired
    private GitHubModelsService gitHubModelsService;

    @Autowired
    private EmailService emailService;

    @Async
    @EventListener
    public void handleReportRequested(ReportRequestedEvent event) {
        // 1. Calcular agregados
        LocalDateTime from = event.getFrom().atStartOfDay();
        LocalDateTime to = event.getTo().atTime(LocalTime.MAX);
        Map<String, Object> agg = aggregationService.calculateAggregates(
            from,
            to,
            event.getBranch()
        );

        // 2. Obtener resumen del LLM
        String summaryText;
        try {
            summaryText = gitHubModelsService.generateSummary(agg);
        } catch (Exception e) {
            // Si falla el LLM, usamos un texto de respaldo
            summaryText = "Resumen no disponible en este momento.\n\n";
        }

        // 3. Construir correo con el resumen + datos completos
        String subject = String.format(
            "Reporte Semanal Oreo - %s a %s",
            event.getFrom(),
            event.getTo()
        );

        String body =
            summaryText +
            "\n\n---\nDatos completos:\n" +
            "- Total unidades: " +
            agg.get("totalUnits") +
            "\n" +
            "- Ingresos totales: $" +
            agg.get("totalRevenue") +
            "\n" +
            "- SKU más vendido: " +
            agg.get("topSku") +
            "\n" +
            "- Sucursal líder: " +
            agg.get("topBranch") +
            "\n";

        // 4. Enviar correo
        emailService.sendEmail(event.getEmailTo(), subject, body);
    }
}
