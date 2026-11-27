package com.estudo.tasks_api.repository;

import com.estudo.tasks_api.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}