package com.tutorial.hexagonalarchitecture.application.usecases;

import com.tutorial.hexagonalarchitecture.domain.vo.Title;
import com.tutorial.hexagonalarchitecture.domain.vo.Id;
import com.tutorial.hexagonalarchitecture.domain.entity.Note;

import java.util.List;

public interface NoteUseCase {
    void createNote(Title title, String content);

    void updateNote(Id id, Note note );

    void deleteNote(Id id);

    List<Note> getNotes();
}
