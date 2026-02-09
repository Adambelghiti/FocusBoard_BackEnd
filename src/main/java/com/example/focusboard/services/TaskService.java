package com.example.focusboard.services;

import org.springframework.stereotype.Service;
import com.example.focusboard.repositories.TaskRepository;
import com.example.focusboard.entities.Task;
import java.util.List;
@Service
public class TaskService {

    private TaskRepository taskRepository;
    public TaskService(TaskRepository taskRepository){
        this.taskRepository=taskRepository;
    }

    public List<Task> findAll(){
        return this.taskRepository.findAll();
    }

    public Task CreateTask(Task task ){
        return this.taskRepository.save(task);
    }

    public Task findById(Long id){
        return this.taskRepository.findById(id).orElse(null);
    }
}
