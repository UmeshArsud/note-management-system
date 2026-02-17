package com.notesapp.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Note implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String title;
    private String content;
    private final String timestamp;

    public Note(int id, String title, String content) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
    }

    // Constructor for loading from file
    public Note(int id, String title, String content, String timestamp) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.timestamp = timestamp;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getContent() { return content; }

    // Format for file storage (Pipe separated)
    public String toFileString() {
        return id + "|" + title + "|" + content + "|" + timestamp;
    }

    @Override
    public String toString() {
        return String.format("[ID: %d] %s (Last Modified: %s)\n    %s", id, title, timestamp, content);
    }
}
