package com.example.project.event;

import java.time.LocalDate;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

@Getter
public class ReportRequestedEvent extends ApplicationEvent {

    private final String requestId;
    private final LocalDate from;
    private final LocalDate to;
    private final String branch; // null para CENTRAL
    private final String emailTo;
    private final boolean premium; // Para el reto bonus

    public ReportRequestedEvent(
        Object source,
        String requestId,
        LocalDate from,
        LocalDate to,
        String branch,
        String emailTo,
        boolean premium
    ) {
        super(source);
        this.requestId = requestId;
        this.from = from;
        this.to = to;
        this.branch = branch;
        this.emailTo = emailTo;
        this.premium = premium;
    }
}
