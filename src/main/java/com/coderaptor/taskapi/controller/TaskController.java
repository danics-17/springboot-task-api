package com.coderaptor.taskapi.controller;

import com.coderaptor.taskapi.service.TaskService;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import com.coderaptor.taskapi.dto.TaskRequest;
import com.coderaptor.taskapi.dto.TaskResponse;

import java.util.List;

@RestController
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    //http://localhost:8080/tasks
    @GetMapping("/tasks")
    public List<TaskResponse> getAll(){
        return taskService.getAllTasks();
    }

    @GetMapping("/tasks/{id}")
    public TaskResponse getTaskById(@PathVariable(value = "id") Long id){
        return taskService.getTaskById(id);
    }

    @PostMapping("/tasks")
    public TaskResponse createTask(@Valid @RequestBody TaskRequest request){
        return taskService.createTask(request);
    }

    @PutMapping("/tasks/{id}")
    public TaskResponse updateTask(@PathVariable Long id, @Valid @RequestBody TaskRequest request){
        return taskService.updateTask(id, request);
    }

    @DeleteMapping("/tasks/{id}")
    public void deleteTask(@PathVariable Long id){
        taskService.deleteTask(id);
    }

}
