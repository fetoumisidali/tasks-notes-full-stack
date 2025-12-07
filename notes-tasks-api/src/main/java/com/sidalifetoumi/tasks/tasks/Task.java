package com.sidalifetoumi.tasks.tasks;

import com.sidalifetoumi.tasks.projects.Project;
import com.sidalifetoumi.tasks.tasks.enums.TaskStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.sidalifetoumi.tasks.tasks.enums.TaskPriority;

/*
    @Author Fetoumi Sidali
    @Created 12/6/2025
*/
@Getter @Setter
@Entity
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(nullable = false)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private TaskPriority priority;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private TaskStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id")
    private Project project;


}
