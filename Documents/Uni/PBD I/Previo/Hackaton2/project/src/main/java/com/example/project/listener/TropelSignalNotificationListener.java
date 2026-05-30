package com.example.project.listener;

import com.example.project.entity.NotificationLog;
import com.example.project.entity.TropelSignal;
import com.example.project.enums.NotifStatus;
import com.example.project.enums.SignalStatus;
import com.example.project.event.TropelSignalCreatedEvent;
import com.example.project.repository.NotificationLogRepository;
import com.example.project.repository.TropelSignalRepository;
import java.time.Instant;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
@RequiredArgsConstructor
@Slf4j
public class TropelSignalNotificationListener {

    private final TropelSignalRepository signalRepository;
    private final NotificationLogRepository notificationLogRepository;
    private final JavaMailSender mailSender;

    @Async("taskExecutor")
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void handleSignalCreated(TropelSignalCreatedEvent event) {
        Long signalId = event.getSignalId();
        TropelSignal signal = signalRepository
            .findById(signalId)
            .orElseThrow(() ->
                new IllegalStateException("Señal no encontrada en listener")
            );

        // Cambiar estado a PROCESANDO
        signal.setStatus(SignalStatus.PROCESANDO);
        signalRepository.save(signal);

        String recipient = signal.getGuardian().getNotificationEmail();
        String subject =
            "Alerta TropelCare: " +
            signal.getSignalType() +
            " - " +
            signal.getTropel().getName();
        String text = buildEmailBody(signal);

        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(recipient);
            message.setSubject(subject);
            message.setText(text);
            mailSender.send(message);

            // Éxito
            signal.setStatus(SignalStatus.ATENDIDA);
            signalRepository.save(signal);

            NotificationLog logEntry = NotificationLog.builder()
                .signal(signal)
                .recipientEmail(recipient)
                .subject(subject)
                .notifStatus(NotifStatus.SENT)
                .sentAt(Instant.now())
                .build();
            notificationLogRepository.save(logEntry);

            log.info(
                "[TROPEL-LOG] Signal ID: {} | Tropel: {} | Type: {} | Severity: {} | Unit: {} | Thread: {} | Status: ATENDIDA",
                signal.getId(),
                signal.getTropel().getName(),
                signal.getSignalType(),
                signal.getSeverity(),
                signal.getAssignedUnit(),
                Thread.currentThread().getName()
            );
        } catch (Exception e) {
            log.error("Error enviando correo para señal {}", signalId, e);
            signal.setStatus(SignalStatus.ERROR);
            signalRepository.save(signal);

            NotificationLog logEntry = NotificationLog.builder()
                .signal(signal)
                .recipientEmail(recipient)
                .subject(subject)
                .notifStatus(NotifStatus.FAILED)
                .errorMessage(e.getMessage())
                .build();
            notificationLogRepository.save(logEntry);

            log.info(
                "[TROPEL-LOG] Signal ID: {} | Tropel: {} | Type: {} | Severity: {} | Unit: {} | Thread: {} | Status: ERROR",
                signal.getId(),
                signal.getTropel().getName(),
                signal.getSignalType(),
                signal.getSeverity(),
                signal.getAssignedUnit(),
                Thread.currentThread().getName()
            );
        }
    }

    private String buildEmailBody(TropelSignal signal) {
        return String.format(
            """
            *** Alerta del TropelCare Signal Engine ***

            Tropel: %s (%s)
            Estado actual: %s | Energía: %d | Chaos: %d
            Sector: %s

            Señal recibida: %s
            Gravedad: %s
            Acción recomendada: %s
            Unidad asignada: %s

            Nota de personalidad: %s

            Por favor, atienda la situación lo antes posible.
            """,
            signal.getTropel().getName(),
            signal.getTropel().getSpecies(),
            signal.getTropel().getVitalState(),
            signal.getTropel().getEnergyLevel(),
            signal.getTropel().getChaosIndex(),
            signal.getTropel().getSector().getSectorCode(),
            signal.getSignalType(),
            signal.getSeverity(),
            signal.getRecommendedAction(),
            signal.getAssignedUnit(),
            signal.getPersonalityNote() != null
                ? signal.getPersonalityNote()
                : "N/A"
        );
    }
}
