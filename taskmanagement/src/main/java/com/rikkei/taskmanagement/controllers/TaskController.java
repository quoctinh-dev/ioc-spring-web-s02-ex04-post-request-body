package com.rikkei.taskmanagement.controllers;

import com.rikkei.taskmanagement.models.Task;
import com.rikkei.taskmanagement.services.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {
   private final TaskService taskService;

   @Autowired
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("")
    public ResponseEntity<List<Task>> findAllTasks(
            @RequestParam(required = false , defaultValue = "") String search
    )
    {
        return ResponseEntity.ok(taskService.findAllTasks().stream()
                .filter(task -> task.getTitle() != null && task.getTitle().toLowerCase().contains(search)).toList()
        );
    }

    @PostMapping
    public ResponseEntity<Task> createTask(
            @RequestBody Task newTask
    ) {

        Task task = taskService.createTask(newTask);

        if (task == null) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(task);
    }


}
