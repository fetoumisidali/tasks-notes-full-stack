package com.sidalifetoumi.tasks.projects;

import com.sidalifetoumi.tasks.tasks.Task;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

/*
    @Author Fetoumi Sidali
    @Created 12/7/2025
*/

@Getter @Setter
@Entity
public class Project {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    @Column(nullable = false,unique = true)
    String title;

    @OneToMany(mappedBy = "project",cascade = CascadeType.REMOVE,fetch = FetchType.LAZY,orphanRemoval = true)
    List<Task> tasks;
}
