package com.sidalifetoumi.tasks.tasks;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/*
    @Author Fetoumi Sidali
    @Created 12/6/2025
*/
@Repository
public interface TaskRepository extends JpaRepository<Task,Long> {
}
