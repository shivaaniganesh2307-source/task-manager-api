package com.shivaani.taskmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.shivaani.taskmanager.model.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {
}