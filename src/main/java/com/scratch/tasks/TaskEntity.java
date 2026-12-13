package com.scratch.tasks;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor(force = true)
@Entity
@Table(name = "allTasks")
class TaskEntity {
    private String taskName;
    private String taskDescription;
    private String assignee;
    private String assignedBy;
    private String status;
    private String createdByHidden;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer taskId;
}

