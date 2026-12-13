package com.scratch.tasks;

public record TaskResponseDTO(
        Integer taskId,
        String taskName,
        String taskDescription,
        String assignee,
        String assignedBy,
        String status) {
}

// If record not used, need to create a class with all final fields, initialize in all Args constructor
// Write getters for each
/*
public class TaskResponseDTO {
    final Integer taskId;
    final String taskName;
    final String taskDescription;
    final String assignee;
    final String assignedBy;
    final String status;

    public TaskResponseDTO(Integer taskId, String taskName, String taskDescription, String assignee, String assignedBy, String status) {
        this.taskId = taskId;
        this.taskName = taskName;
        this.taskDescription = taskDescription;
        this.assignee = assignee;
        this.assignedBy = assignedBy;
        this.status = status;
    }

    public Integer getTaskId() {
        return taskId;
    }

    public String getTaskName() {
        return taskName;
    }

    public String getTaskDescription() {
        return taskDescription;
    }

    public String getAssignee() {
        return assignee;
    }

    public String getAssignedBy() {
        return assignedBy;
    }

    public String getStatus() {
        return status;
    }
}
*/
