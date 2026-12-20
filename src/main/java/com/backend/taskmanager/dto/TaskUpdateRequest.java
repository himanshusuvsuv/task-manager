package com.backend.taskmanager.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class TaskUpdateRequest {

    @NotBlank
    private String title;

    private String description;

    @NotNull
    private Long version;

    // Getters and setters
    public String getTitle() {return title;}
    public void setTitle(String title) {this.title = title;}
    public String getDescription() {return description;}
    public void setDescription(String description) {this.description = description;}
    public Long getVersion() {return version;}
    public void setVersion(Long version) {this.version = version;}
}
