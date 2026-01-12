package com.example.demo.controller;
import com.example.demo.dto.TaskRequest;


import com.example.demo.entity.*;
import com.example.demo.repository.*;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;
    private final TagRepository tagRepository;

    public TaskController(TaskRepository taskRepository,
                          ProjectRepository projectRepository,
                          TagRepository tagRepository) {
        this.taskRepository = taskRepository;
        this.projectRepository = projectRepository;
        this.tagRepository = tagRepository;
    }

    @PostMapping
    public Task createTask(@RequestBody TaskRequest request) {

        Project project = projectRepository.findById(request.getProjectId())
                .orElseThrow();

        Set<Tag> tags = tagRepository.findAllById(request.getTagIds())
                .stream().collect(java.util.stream.Collectors.toSet());

        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setProject(project);
        task.setTags(tags);

        return taskRepository.save(task);
    }
}
