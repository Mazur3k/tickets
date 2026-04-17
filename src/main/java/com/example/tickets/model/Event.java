package com.example.tickets.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name = "Events")
public class Event {
    @Id
    @GeneratedValue
    private UUID id;
    private String name;
    private EventType eventType;

    public Event() {
    }

    public Event(String name, EventType eventType) {
        this.name = name;
        this.eventType = eventType;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public EventType getEventType() {
        return eventType;
    }

    public void setEventType(EventType eventType) {
        this.eventType = eventType;
    }
}
