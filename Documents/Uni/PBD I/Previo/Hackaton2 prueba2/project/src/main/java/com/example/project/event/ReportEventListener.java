package com.example.project.event;

import com.example.project.event.ReportRequestedEvent;
import com.example.project.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.mail.MailException;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
public class ReportEventListener {

    @Autowired
    private SalesAggregationService aggregationService;

    @Autowired
    private GitHubModelsService githubModelsService;

    @Autowired
    private EmailService emailService;

    @Async
    @EventListener
    public void handleReportRequest(ReportRequestedEvent event) {
        try {
            // 1. Calcular agregados
            SalesAggregates aggregates = aggregationService.calculateAggregates(
                event.getFrom(),
                event.getTo(),
                event.getBranch()
            );

            // 2. Generar resumen con LLM
            String summary = githubModelsService.generateSummary(aggregates);

            // 3. Enviar email
            String subject = String.format(
                "Reporte Semanal Oreo - %s a %s",
                event.getFrom(),
                event.getTo()
            );
            emailService.sendSummaryEmail(
                event.getEmailTo(),
                subject,
                summary,
                aggregates,
                event.isPremium()
            );

            // Opcional: Log de éxito
            System.out.println("✅ Reporte enviado a " + event.getEmailTo());
        } catch (MailException e) {
            System.err.println("❌ Error enviando email: " + e.getMessage());
            // En producción: enviar a cola de reintentos
        } catch (Exception e) {
            System.err.println(
                "❌ Error procesando reporte: " + e.getMessage()
            );
        }
    }
}
