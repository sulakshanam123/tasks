package com.scratch.tasks;


import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/tasks")
public class TasksController {
    private TaskServiceImplementation tasksService;

    @PostMapping
    public ResponseEntity<TaskResponseDTO> createTask(@RequestBody TaskResponseDTO taskResponseDTO) {
        TaskResponseDTO savedTask = tasksService.createTask(taskResponseDTO);
        return new ResponseEntity<>(savedTask, HttpStatus.CREATED);
    }

    @GetMapping
    public List<TaskResponseDTO> getAllFromServiceTasks() {
        List<TaskResponseDTO> tasks = tasksService.getAllTasks();
        return tasks;
    }

    @GetMapping("/{id}")
    public TaskResponseDTO getTaskById(@PathVariable Integer id) {
        TaskResponseDTO task = tasksService.getTaskById(id);
        return task;
    }

    @PutMapping("/{id}")
    public TaskResponseDTO updateTask(@PathVariable Integer id, @RequestBody TaskResponseDTO task) {
        return tasksService.updateTaskById(id, task);
    }

    @DeleteMapping
    public String deleteTask(@RequestParam Integer id) {
        return tasksService.deleteTask(id);
    }

}
