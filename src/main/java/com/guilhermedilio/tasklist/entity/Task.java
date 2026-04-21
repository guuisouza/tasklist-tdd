package com.guilhermedilio.tasklist.entity;

import com.guilhermedilio.tasklist.entity.enums.StatusTask;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.OffsetDateTime;

@Entity
@Builder
@Table(name = "tasks", schema = "tarefas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Task {

  @Id
  @Column(name = "id")
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(length = 75, nullable = false)
  private String name;

  @Column(columnDefinition = "TEXT", nullable = false)
  private String description;

  @Enumerated(value = EnumType.STRING)
  @Column(nullable = false)
  private StatusTask status;

  @Column(columnDefinition = "TEXT", nullable = false)
  private String details;

  @CreationTimestamp
  @Column(name = "created_at", updatable = false)
  private OffsetDateTime createdAt;

  @UpdateTimestamp
  @Column(name = "updated_at")
  private OffsetDateTime updatedAt;
}
