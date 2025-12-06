package com.sidalifetoumi.tasks.notes;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/*
    @Author Fetoumi Sidali
    @Created 12/6/2025
*/
@Repository
public interface NoteRepository extends JpaRepository<Note,Long> {
}
