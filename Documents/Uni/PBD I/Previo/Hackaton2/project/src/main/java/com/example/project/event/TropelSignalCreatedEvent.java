package com.example.project.event;

import lombok.Getter;
import org.springframework.context.ApplicationEvent;

@Getter
public class TropelSignalCreatedEvent extends ApplicationEvent {

    private final Long signalId;

    public TropelSignalCreatedEvent(Long signalId) {
        super(signalId);
        this.signalId = signalId;
    }
}
