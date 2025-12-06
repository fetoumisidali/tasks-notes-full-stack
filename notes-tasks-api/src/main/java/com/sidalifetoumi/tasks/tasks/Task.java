package com.sidalifetoumi.tasks.tasks;

import com.sidalifetoumi.tasks.tasks.enums.TaskPriority;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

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

    @Enumerated(EnumType.STRING)
    private TaskPriority priority;


}
