package com.sidalifetoumi.tasks.projects;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/*
    @Author Fetoumi Sidali
    @Created 12/7/2025
*/
@Repository
public interface ProjectRepository extends JpaRepository<Project,Long> {
}
