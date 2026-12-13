package com.scratch.tasks;

public class TaskMapper {

    public static TaskResponseDTO mapToTaskResponseDto(TaskEntity task) {
        return new TaskResponseDTO(
                task.getTaskId(),
                task.getTaskName(),
                task.getTaskDescription(),
                task.getAssignee(),
                task.getAssignedBy(),
                task.getStatus()
        );
    }

    public static TaskEntity mapToTaskEntity(TaskResponseDTO taskDTO) {
        // Not able to skip some fields in this way, because it calls constructor with all args
        // hence needs all fields
/*
        return new TaskEntity(
                taskDTO.taskName(),
                taskDTO.taskDescription(),
                taskDTO.assignee(),
                taskDTO.assignedBy(),
                taskDTO.status(),
                taskDTO.taskId()
        );
*/
        // Can set a few and leave some fields using set methods on object
        // leaving the createdBy field as it is hidden from outside

        TaskEntity entity = new TaskEntity();
//        entity.setTaskId(taskDTO.taskId());
        entity.setTaskName(taskDTO.taskName());
        entity.setTaskDescription(taskDTO.taskDescription());
        entity.setAssignedBy(taskDTO.assignedBy());
        entity.setAssignee(taskDTO.assignee());
        entity.setStatus(taskDTO.status());
        return entity;
    }

    ;
}