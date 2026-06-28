package com.rikkei.taskmanagement.services;


import com.rikkei.taskmanagement.models.Task;
import com.rikkei.taskmanagement.models.User;
import com.rikkei.taskmanagement.repositories.TaskRepository;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    private final TaskRepository taskRepository;
    private final UserService userService;

    @Autowired
    public TaskService(TaskRepository taskRepository, UserService userService) {
        this.taskRepository = taskRepository;
        this.userService = userService;
    }


    public List<Task> findAllTasks() {
        return taskRepository.getTasks();
    }

    public Task createTask(Task newTask) {

        User user = userService.findById(
                newTask.getAssignedTo().getId()
        );

        if (user == null) {
            return null;
        }

        newTask.setAssignedTo(user);

        return taskRepository.save(newTask);
    }


}
