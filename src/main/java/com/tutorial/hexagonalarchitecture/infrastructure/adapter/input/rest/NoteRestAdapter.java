package com.tutorial.hexagonalarchitecture.infrastructure.adapter.input.rest;


import com.tutorial.hexagonalarchitecture.application.usecases.NoteUseCase;
import com.tutorial.hexagonalarchitecture.domain.entity.Note;
import com.tutorial.hexagonalarchitecture.domain.vo.Id;
import com.tutorial.hexagonalarchitecture.domain.vo.Title;
import com.tutorial.hexagonalarchitecture.infrastructure.adapter.output.mapper.NoteMapper;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class NoteRestAdapter {

    private final NoteUseCase noteUseCase;

    public NoteRestAdapter(NoteUseCase noteUseCase) {
        this.noteUseCase = noteUseCase;
    }


    @PostMapping("/note")
    public void createNote(@RequestBody NotePayload notePayload) {

        noteUseCase.createNote(Title.of(notePayload.title()), notePayload.content());
    }

    @PutMapping("/{id}/note")
    public void updateNote(@RequestBody NotePayload notePayload, @PathVariable String id) {

        Note note = Note.of(Title.of(notePayload.title()), notePayload.content());
        noteUseCase.updateNote(Id.withId(id), note);
    }


    @GetMapping("/notes")
    public List<NoteResponse> getNotes() {

        return noteUseCase.getNotes().stream()
                .map(NoteMapper::noteToNoteResponse)
                .toList();
    }

    @DeleteMapping("/{id}")
    public void deleteNote(@PathVariable String id) {
        noteUseCase.deleteNote(Id.withId(id));
    }
}
