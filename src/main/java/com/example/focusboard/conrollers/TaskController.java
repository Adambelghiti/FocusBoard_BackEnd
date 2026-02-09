package com.example.focusboard.conrollers;

import com.example.focusboard.dto.TaskCreateDTO;
import com.example.focusboard.entities.Task;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.focusboard.services.TaskService;

import java.util.List;

@RestController
@RequestMapping ("/tasks")
@CrossOrigin(origins = "http://localhost:4200")
public class TaskController {

    private TaskService taskService;

    @Autowired
    public TaskController(TaskService taskService){
        this.taskService= taskService;
    }

    @GetMapping
    public List<Task> getAllTasks(){
        return this.taskService.findAll();
    }

    @GetMapping("/id")
    public Task findById(@PathVariable Long id){
        return this.taskService.findById(id);
    }

    @PostMapping
    public Task CreateTask(@Valid @RequestBody TaskCreateDTO dto){
        Task task= new Task(
            dto.getTitle(),
            dto.getDescription(),
            dto.getStatus()
        );
        return this.taskService.CreateTask(task);
    }
}
