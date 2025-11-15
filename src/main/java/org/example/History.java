package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;

@ToString
@EqualsAndHashCode
public class History {

    private LocalDateTime timechanged;
    private double newNote;

    private String reason;

    public History(LocalDateTime timechanged, double newNote, String reason) {
        this.timechanged = timechanged;
        this.newNote = newNote;
        this.reason = reason;
    }

    public LocalDateTime getTimechanged() {
        return timechanged;
    }

    public void setTimechanged(LocalDateTime timechanged) {
        this.timechanged = timechanged;
    }

    public double getNewNote() {
        return newNote;
    }

    public void setNewNote(double newNote) {
        this.newNote = newNote;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}
