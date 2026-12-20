package com.backend.taskmanager.controller;

import com.backend.taskmanager.dto.TaskRequest;
import com.backend.taskmanager.dto.TaskResponse;
import com.backend.taskmanager.dto.TaskUpdateRequest;
import com.backend.taskmanager.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController  /// Marks this class as a REST API controller.
@RequestMapping("/api/tasks")  /// Defines the base URL.
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    /// [@RequestBody] Converts incoming JSON into a Java object.
    @PostMapping
    public TaskResponse createTask(@Valid @RequestBody TaskRequest request) {
        return taskService.createTask(request);
    }

    @GetMapping
    public ResponseEntity<Page<TaskResponse>> getTasks(
            @PageableDefault(size = 10, sort = "id") Pageable pageable,
            @RequestParam(required = false) Boolean completed,
            @RequestParam(required = false) String keyword) {
        return ResponseEntity.ok(taskService.getTasks(completed, keyword, pageable));
    }

    @GetMapping("/{id}")
    public TaskResponse getTaskById(@PathVariable Long id) {
        return taskService.getTaskById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> updateTask(@PathVariable Long id, @Valid @RequestBody TaskUpdateRequest request) {
        return ResponseEntity.ok(taskService.updateTask(id, request));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<TaskResponse> updateTaskStatus(
            @PathVariable Long id,
            @RequestParam boolean completed) {

        return ResponseEntity.ok(taskService.updateTaskStatus(id, completed));
    }

}

/// We are sending JSON body from our request and spring automatically maps it to (say) TaskRequest
/// We just need to specify in controller what kinda request we are making

/// @PathVariables
/// @RequestBody
/// @RequestParam (query params)
