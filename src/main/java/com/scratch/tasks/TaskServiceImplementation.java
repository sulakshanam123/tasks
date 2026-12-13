package com.scratch.tasks;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@AllArgsConstructor
@Service
public class TaskServiceImplementation implements TasksService {
    final private TasksRepository tasksRepository;

    // constructor to initialize taskRepository, no need to write because of @AllArgsConstructor
//    TaskServiceImplementation(TasksRepository tasksRepository) {
//        this.tasksRepository = tasksRepository;
//    }

    @Override
    public TaskResponseDTO createTask(TaskResponseDTO taskResponseDTO) {
        TaskEntity task = TaskMapper.mapToTaskEntity(taskResponseDTO);
        TaskEntity savedTask = tasksRepository.save(task);
        return TaskMapper.mapToTaskResponseDto(savedTask);
    }

    @Override
    public List<TaskResponseDTO> getAllTasks() {
        List<TaskEntity> tasks = tasksRepository.findAll();
        List<TaskResponseDTO> tasksDtoList = tasks.stream()
                .map(task -> (TaskMapper.mapToTaskResponseDto(task)))
                .collect(Collectors.toList());
        return tasksDtoList;
    }

    @Override
    public TaskResponseDTO getTaskById(Integer id) {
        TaskEntity task = tasksRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Record with " + id + " not found!"));
        return TaskMapper.mapToTaskResponseDto(task);
    }

    @Override
    public TaskResponseDTO updateTaskById(Integer id, TaskResponseDTO updatedTask) {
        TaskEntity task = tasksRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Record with id " + id + " not found!"));
        task.setStatus(updatedTask.status());
        TaskEntity savedTask = tasksRepository.save(task);
        return TaskMapper.mapToTaskResponseDto(savedTask);
    }


    public String deleteTask(Integer id) {
        TaskEntity task = tasksRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task with id: " + id + " not found."));
        tasksRepository.delete(task);
        return "Task with id : " + id + "deleted.";
    }
}
