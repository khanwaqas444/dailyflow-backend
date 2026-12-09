
package com.dailyflow.taskservice.service;

import com.dailyflow.taskservice.dto.TaskRequest;
import com.dailyflow.taskservice.dto.TaskResponse;
import com.dailyflow.taskservice.entity.Task;
import com.dailyflow.taskservice.exception.ResourceNotFoundException;
import com.dailyflow.taskservice.repository.TaskRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // CREATE TASK
    public TaskResponse createTask(TaskRequest request) {

        Task task = new Task();

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setPriority(request.getPriority());
        task.setDueDate(request.getDueDate());
        task.setUserId(request.getUserId());

        // Default status
        task.setStatus("PENDING");

        Task savedTask = taskRepository.save(task);

        return mapToResponse(savedTask);
    }

    // GET ALL TASKS
    public List<TaskResponse> getAllTasks() {

        return taskRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // GET TASK BY ID
    public TaskResponse getTaskById(Long id) {

        return mapToResponse(findTask(id));
    }

    // EDIT TASK
    public TaskResponse updateTask(Long id, TaskRequest request) {

        Task task = findTask(id);

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setPriority(request.getPriority());
        task.setDueDate(request.getDueDate());

        // Existing userId and status are preserved.
        return mapToResponse(taskRepository.save(task));
    }

    // UPDATE TASK STATUS
    public TaskResponse updateTaskStatus(Long id, String status) {

        Task task = findTask(id);

        if (status == null ||
                (!status.equalsIgnoreCase("PENDING") &&
                        !status.equalsIgnoreCase("COMPLETED"))) {

            throw new IllegalArgumentException(
                    "Status must be PENDING or COMPLETED"
            );
        }

        task.setStatus(status.toUpperCase());

        return mapToResponse(taskRepository.save(task));
    }

    // DELETE TASK
    public void deleteTask(Long id) {

        Task task = findTask(id);

        taskRepository.delete(task);
    }

    // FIND TASK
    private Task findTask(Long id) {

        return taskRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Task not found with ID: " + id
                        )
                );
    }

    // ENTITY TO RESPONSE DTO
    private TaskResponse mapToResponse(Task task) {

        TaskResponse response = new TaskResponse();

        response.setId(task.getId());
        response.setTitle(task.getTitle());
        response.setDescription(task.getDescription());
        response.setStatus(task.getStatus());
        response.setPriority(task.getPriority());
        response.setDueDate(task.getDueDate());
        response.setCreatedAt(task.getCreatedAt());
        response.setUpdatedAt(task.getUpdatedAt());
        response.setUserId(task.getUserId());

        return response;
    }
}
