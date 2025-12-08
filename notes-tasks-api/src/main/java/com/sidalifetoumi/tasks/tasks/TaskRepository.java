package com.sidalifetoumi.tasks.tasks;

import com.sidalifetoumi.tasks.tasks.enums.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/*
    @Author Fetoumi Sidali
    @Created 12/6/2025
*/
@Repository
public interface TaskRepository extends JpaRepository<Task,Long> {
    List<Task> findByProjectId(Long projectId);
    List<Task> findByStatusAndProjectId(TaskStatus status,Long id);
}
