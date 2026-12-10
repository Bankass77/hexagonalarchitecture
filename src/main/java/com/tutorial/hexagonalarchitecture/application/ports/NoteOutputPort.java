package com.tutorial.hexagonalarchitecture.application.ports;

import com.tutorial.hexagonalarchitecture.domain.entity.Note;
import com.tutorial.hexagonalarchitecture.domain.vo.Id;

import java.util.List;

public interface NoteOutputPort {
    void persistNote(Note note);

    void updateNote(Id id , Note note);

    void deleteNote(Id id);

    List<Note> getNotes();
}
