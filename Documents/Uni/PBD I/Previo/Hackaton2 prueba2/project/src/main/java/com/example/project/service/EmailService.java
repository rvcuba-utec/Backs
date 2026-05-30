package com.example.project.service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import java.time.LocalDate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendSummaryEmail(
        String to,
        String subject,
        String summary,
        SalesAggregates aggregates,
        boolean premium
    ) throws MessagingException {
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(
            message,
            true,
            "UTF-8"
        );

        helper.setTo(to);
        helper.setSubject(subject);
        helper.setFrom("noreply@oreo-insights.com");

        if (premium) {
            helper.setText(buildPremiumHtml(summary, aggregates), true);
            // Para PDF adjunto (bonus):
            // helper.addAttachment("reporte-oreo.pdf", new FileSystemResource("path/to/file.pdf"));
        } else {
            helper.setText(buildSimpleHtml(summary, aggregates), true);
        }

        mailSender.send(message);
    }

    private String buildSimpleHtml(String summary, SalesAggregates aggregates) {
        return String.format(
            """
            <!DOCTYPE html>
            <html>
            <head><style>
                body { font-family: Arial, sans-serif; line-height: 1.6; color: #333; }
                .header { background: linear-gradient(135deg, #6B46C1, #9F7AEA); color: white; padding: 20px; border-radius: 8px 8px 0 0; }
                .content { padding: 20px; background: #f8f9fa; }
                .metrics { display: grid; grid-template-columns: repeat(2, 1fr); gap: 10px; margin: 20px 0; }
                .metric { background: white; padding: 15px; border-radius: 6px; text-align: center; box-shadow: 0 2px 4px rgba(0,0,0,0.1); }
                .metric-value { font-size: 24px; font-weight: bold; color: #6B46C1; }
                .summary { background: white; padding: 20px; border-radius: 6px; margin-top: 20px; }
            </style></head>
            <body>
                <div class="header"><h1>🍪 Reporte Semanal Oreo</h1></div>
                <div class="content">
                    <p><strong>Período:</strong> %s a %s<br>
                    <strong>Sucursal:</strong> %s</p>

                    <div class="metrics">
                        <div class="metric"><div class="metric-value">%d</div><div>Unidades</div></div>
                        <div class="metric"><div class="metric-value">$%.2f</div><div>Revenue</div></div>
                        <div class="metric"><div class="metric-value">%s</div><div>SKU Top</div></div>
                        <div class="metric"><div class="metric-value">%s</div><div>Branch Top</div></div>
                    </div>

                    <div class="summary">
                        <h3>📝 Resumen Ejecutivo</h3>
                        <p>%s</p>
                    </div>

                    <p style="margin-top:30px;font-size:12px;color:#666">
                        Generado automáticamente por Oreo Insight Factory 🤖
                    </p>
                </div>
            </body>
            </html>
            """,
            aggregates.getFrom(),
            aggregates.getTo(),
            aggregates.getBranchFilter() != null
                ? aggregates.getBranchFilter()
                : "Todas",
            aggregates.getTotalUnits(),
            aggregates.getTotalRevenue().doubleValue(),
            aggregates.getTopSku(),
            aggregates.getTopBranch(),
            summary
        );
    }

    private String buildPremiumHtml(
        String summary,
        SalesAggregates aggregates
    ) {
        // Versión premium con gráfico QuickChart.io
        String chartUrl = String.format(
            "https://quickchart.io/chart?c={type:'bar',data:{labels:['%s'],datasets:[{label:'Unidades',data:[%d],backgroundColor:'#6B46C1'}]}}",
            aggregates.getTopSku(),
            aggregates.getTotalUnits()
        );

        return buildSimpleHtml(summary, aggregates).replace(
            "</body>",
            String.format(
                "<div style='text-align:center;margin:20px'><img src='%s' alt='Gráfico de ventas' style='max-width:100%%;border-radius:8px'/></div></body>",
                chartUrl
            )
        );
    }
}
