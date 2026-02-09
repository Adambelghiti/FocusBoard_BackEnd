package com.example.focusboard.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.focusboard.entities.Task;

public interface TaskRepository extends JpaRepository<Task,Long> {
}
