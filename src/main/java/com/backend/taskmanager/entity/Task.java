package com.backend.taskmanager.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity  // Tells JPA this Java class represents a database entity.
@Table(name = "tasks")  // Specifies the database table name.
// Hibernate should automatically create a tasks table (if not already present) in PostgreSQL when the application starts.
public class Task {

    @Id  // Marks the primary key.
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // Lets the database generate the ID.
    private Long id;

    @Column(nullable = false)  // Makes the column non-nullable.
    private String title;

    private String description;

    private boolean completed = false;

    private LocalDateTime createdAt = LocalDateTime.now();

    @Version
    private Long version;

    // Getters and setters
    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public Long getVersion() {return version;}
    public void setVersion(Long version) {this.version = version;}
}
