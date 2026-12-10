package com.tutorial.hexagonalarchitecture.application.ports;

import com.tutorial.hexagonalarchitecture.domain.vo.Title;
import com.tutorial.hexagonalarchitecture.application.usecases.NoteUseCase;
import com.tutorial.hexagonalarchitecture.domain.vo.Id;
import com.tutorial.hexagonalarchitecture.domain.entity.Note;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class NoteInputPort implements NoteUseCase {

    private final NoteOutputPort noteOutputPort;

    public NoteInputPort(NoteOutputPort noteOutputPort) {
        this.noteOutputPort = noteOutputPort;
    }


    @Override
    public void createNote(Title title, String content) {
        var note = Note.of(title, content);
        noteOutputPort.persistNote(note);
    }

    @Override
    public void updateNote(Id id, Note note) {

        if (note.getId().equals(id)) {
            var updatedNote = Note.of(id, note.getTitle(), note.getContent(), Instant.now());
            noteOutputPort.updateNote(id, updatedNote);
        }
        throw new IllegalArgumentException("Note Id is invalid");
    }

    @Override
    public void deleteNote(Id id) {

        var note = noteOutputPort.getNotes().stream().filter(n -> n.getId().equals(id)).findFirst().orElseThrow(() -> new IllegalArgumentException("Note Id is invalid"));
        noteOutputPort.deleteNote(note.getId());
    }

    @Override
    public List<Note> getNotes() {
        return noteOutputPort.getNotes();
    }
}
