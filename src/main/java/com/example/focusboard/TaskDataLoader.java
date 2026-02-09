package com.example.focusboard;
import org.springframework.stereotype.Component;
import org.springframework.boot.CommandLineRunner;
import com.example.focusboard.repositories.TaskRepository;
import com.example.focusboard.entities.Task;

@Component
public class TaskDataLoader implements CommandLineRunner {

    private TaskRepository taskRepository;
    public TaskDataLoader (TaskRepository taskRepository){
        this.taskRepository=taskRepository;
    }

    @Override
    public void run(String... args) throws Exception{

        Task t1= new Task("Task 1","Description 1","Doing");
        Task t2= new Task("Task 2","Description 2","Done");
        Task t3= new Task("Task 3","Description 3","To Do");
        Task t4= new Task("Task 4","Description 4","Doing");
        Task t5= new Task("Task 5","Description 5","Done");

        this.taskRepository.save(t1);
        this.taskRepository.save(t2);
        this.taskRepository.save(t3);
        this.taskRepository.save(t4);
        this.taskRepository.save(t5);
        System.out.println("✔ Loaded 5 Tasks into H2.");
    }
}
