package com.scratch.tasks;

import java.util.List;

public interface TasksService {
    TaskResponseDTO createTask(TaskResponseDTO taskResponse);

    List<TaskResponseDTO> getAllTasks();

    TaskResponseDTO getTaskById(Integer id);

    TaskResponseDTO updateTaskById(Integer id, TaskResponseDTO task);
}
