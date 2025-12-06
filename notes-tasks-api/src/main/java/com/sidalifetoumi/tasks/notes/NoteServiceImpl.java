package com.sidalifetoumi.tasks.notes;

/*
    @Author Fetoumi Sidali
    @Created 12/6/2025
*/

import com.sidalifetoumi.tasks.notes.dto.CreateNoteRequest;
import com.sidalifetoumi.tasks.notes.dto.NoteResponse;
import com.sidalifetoumi.tasks.notes.dto.UpdateNoteRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NoteServiceImpl implements NoteService{

    private final NoteRepository noteRepository;
    private final NoteMapper noteMapper;

    public NoteServiceImpl(NoteRepository noteRepository, NoteMapper noteMapper) {
        this.noteRepository = noteRepository;
        this.noteMapper = noteMapper;
    }

    @Override
    public NoteResponse createNote(CreateNoteRequest createNoteRequest) {
        return null;
    }

    @Override
    public List<NoteResponse> findAllNotes() {
        return List.of();
    }

    @Override
    public NoteResponse findNoteById(Long id) {
        return null;
    }

    @Override
    public NoteResponse updateNote(UpdateNoteRequest updateNoteRequest) {
        return null;
    }

    @Override
    public void deleteNoteById(Long id) {

    }
}
