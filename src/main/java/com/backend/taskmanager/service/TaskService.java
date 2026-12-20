package com.backend.taskmanager.service;

import com.backend.taskmanager.dto.TaskRequest;
import com.backend.taskmanager.dto.TaskResponse;
import com.backend.taskmanager.dto.TaskUpdateRequest;
import com.backend.taskmanager.entity.Task;
import com.backend.taskmanager.exception.ResourceNotFoundException;
import com.backend.taskmanager.repository.TaskRepository;
import jakarta.transaction.Transactional;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/// tells spring that this class is a service component
/// Spring automatically creates and manages its instance (a bean)
@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    /// [@Transactional] is put on the service because we can use multiple repository inside service method
    /// if one fails, all other steps are rolled back.
    @Transactional
    public TaskResponse createTask(TaskRequest request) {
        Task task = new Task();

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());

        Task savedTask = taskRepository.save(task);

        return mapToResponse(savedTask);
    }

    public Page<TaskResponse> getTasks(
            Boolean completed,
            String keyword,
            Pageable pageable) {

        // creating a new variable because reassigning functional param is not a good practice in general.
        String normalizedKeyword = (keyword == null || keyword.isBlank()) ? null : keyword.trim();

        Page<Task> tasks = taskRepository.searchTasks(completed, normalizedKeyword, pageable);

        return tasks.map(this::mapToResponse);
    }

    public TaskResponse getTaskById(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with ID: :" + id));
        return mapToResponse(task);
    }

    public void deleteTask(Long id) {
        if (!taskRepository.existsById(id)) {
            throw new ResourceNotFoundException("Task not found with ID: " + id);
        }
        taskRepository.deleteById(id);
    }

    @Transactional
    public TaskResponse updateTask(Long id, TaskUpdateRequest request) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Task not found with ID: " + id
                ));

        if (!task.getVersion().equals(request.getVersion())) {
            throw new OptimisticLockingFailureException(
                    "Task was modified by another request"
            );
        }

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());

        /// we don't need this because hibernate uses Dirty checking to automatically detect changes
        /// to managed entities and synchronize them with the database during flush or transaction commit.
        /// Therefore, calling save() explicitly is unnecessary when updating an already managed entity inside a transaction.

        // Task updatedTask = taskRepository.save(task);

        return mapToResponse(task);
    }

    @Transactional
    public TaskResponse updateTaskStatus(Long id, boolean completed) {

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with ID: " + id));

        task.setCompleted(completed);

        Task updatedTask = taskRepository.save(task);

        return mapToResponse(updatedTask);
    }

    @Transactional
    public TaskResponse updateTask(Long id, TaskRequest request) {

        Task task = taskRepository.findByIdForUpdate(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Task not found"));

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());

        return mapToResponse(task);
    }

    private TaskResponse mapToResponse(Task task) {
        return new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.isCompleted(),
                task.getCreatedAt(),
                task.getVersion()
        );
    }
}
