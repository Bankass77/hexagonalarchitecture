package com.tutorial.hexagonalarchicture.infrastructure.adapter.input.rest;


import com.tutorial.hexagonalarchicture.application.usecases.NoteUseCase;
import com.tutorial.hexagonalarchicture.domain.entity.Note;
import com.tutorial.hexagonalarchicture.domain.vo.Id;
import com.tutorial.hexagonalarchicture.domain.vo.Title;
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
    private void createNote(@RequestBody NotePayload notePayload) {

        noteUseCase.createNote(Title.of(notePayload.title()), notePayload.content());

    }

    @PutMapping("/{id}/note")
    private void updateNote(@RequestBody NotePayload notePayload, @PathVariable String id) {

        Note note = Note.of(Title.of(notePayload.title()), notePayload.content());
        noteUseCase.updateNote(Id.withId(id), note);
    }


    @GetMapping("/notes")
    private List<Note> getNotes() {

        return noteUseCase.getNotes();
    }

    @DeleteMapping("/{id}")
    private void deleteNote(@PathVariable String id) {
        noteUseCase.deleteNote(Id.withId(id));
    }
}
