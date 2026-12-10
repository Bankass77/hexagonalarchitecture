package com.tutorial.hexagonalarchicture.application.usecases;

import com.tutorial.hexagonalarchicture.domain.vo.Title;
import com.tutorial.hexagonalarchicture.domain.vo.Id;
import com.tutorial.hexagonalarchicture.domain.entity.Note;

import java.util.List;

public interface NoteUseCase {
    void createNote(Title title, String content);

    void updateNote(Id id, Note note );

    void deleteNote(Id id);

    List<Note> getNotes();
}
