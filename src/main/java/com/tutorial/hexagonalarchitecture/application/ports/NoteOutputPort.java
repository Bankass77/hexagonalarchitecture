package com.tutorial.hexagonalarchicture.application.ports;

import com.tutorial.hexagonalarchicture.domain.entity.Note;
import com.tutorial.hexagonalarchicture.domain.vo.Id;

import java.util.List;

public interface NoteOutputPort {
    void persistNote(Note note);

    void updateNote(Id id , Note note);

    void deleteNote(Id id);

    List<Note> getNotes();
}
