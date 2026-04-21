package com.guilhermedilio.tasklist.repository;

import com.guilhermedilio.tasklist.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}
