package com.sidalifetoumi.tasks.notes;

import com.sidalifetoumi.tasks.notes.dto.CreateNoteRequest;
import com.sidalifetoumi.tasks.notes.dto.NoteResponse;
import com.sidalifetoumi.tasks.notes.dto.UpdateNoteRequest;

import java.util.List;
public interface NoteService {
    NoteResponse createNote(CreateNoteRequest createNoteRequest);
    List<NoteResponse> findAllNotes();
    NoteResponse findNoteById(Long id);
    NoteResponse updateNote(UpdateNoteRequest updateNoteRequest);
    void deleteNoteById(Long id);
}

