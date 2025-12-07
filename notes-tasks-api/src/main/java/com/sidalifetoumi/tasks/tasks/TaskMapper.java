package com.sidalifetoumi.tasks.tasks;

import com.sidalifetoumi.tasks.tasks.dto.CreateTaskRequest;
import com.sidalifetoumi.tasks.tasks.dto.TaskResponse;
import com.sidalifetoumi.tasks.tasks.enums.TaskStatus;
import org.springframework.stereotype.Component;

/*
    @Author Fetoumi Sidali
    @Created 12/6/2025
*/
@Component
public class TaskMapper {

    public Task toEntity(CreateTaskRequest createTaskRequest){
        Task task = new Task();
        task.setTitle(createTaskRequest.title());
        task.setPriority(createTaskRequest.priority());
        task.setStatus(TaskStatus.TODO);
        return task;
    }
    public TaskResponse toResponse(Task task){
        return TaskResponse.builder()
                .id(task.getId())
                .title(task.getTitle())
                .priority(task.getPriority().toString())
                .status(task.getStatus().toString())
                .build();
    }
}
