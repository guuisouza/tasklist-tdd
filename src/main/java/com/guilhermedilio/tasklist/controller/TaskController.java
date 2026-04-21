package com.guilhermedilio.tasklist.controller;

import com.guilhermedilio.tasklist.dto.CreateTaskResponseDTO;
import com.guilhermedilio.tasklist.dto.DefaultTaskResponseDTO;
import com.guilhermedilio.tasklist.dto.TaskRequestDTO;
import com.guilhermedilio.tasklist.dto.UpdateTaskRequestDTO;
import com.guilhermedilio.tasklist.service.imp.TaskServiceImp;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {
  private final TaskServiceImp taskService;

  @PostMapping
  public ResponseEntity<CreateTaskResponseDTO> create(@RequestBody @Valid TaskRequestDTO data) {
    CreateTaskResponseDTO response = taskService.create(data);
    return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }

  @GetMapping
  public ResponseEntity<List<DefaultTaskResponseDTO>> findAll() {
    return ResponseEntity.ok(taskService.list());
  }

  @GetMapping("/{id}")
  public ResponseEntity<DefaultTaskResponseDTO> findById(@PathVariable Long id) {
    return ResponseEntity.ok(taskService.findTaskById(id));
  }

  @PatchMapping("/{id}")
  public ResponseEntity<DefaultTaskResponseDTO> update(
          @PathVariable Long id,
          @RequestBody @Valid UpdateTaskRequestDTO data) {
    return ResponseEntity.ok(taskService.updateTask(id, data));
  }

  @PatchMapping("/{id}/complete")
  public ResponseEntity<DefaultTaskResponseDTO> completeTask(@PathVariable Long id) {
    return ResponseEntity.ok(taskService.completeTask(id));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    taskService.deleteTask(id);
    return ResponseEntity.noContent().build();
  }
}
