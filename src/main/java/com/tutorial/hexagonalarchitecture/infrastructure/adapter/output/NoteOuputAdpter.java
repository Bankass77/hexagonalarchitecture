package com.tutorial.hexagonalarchitecture.infrastructure.adapter.output;

import com.tutorial.hexagonalarchitecture.application.ports.NoteOutputPort;
import com.tutorial.hexagonalarchitecture.domain.entity.Note;
import com.tutorial.hexagonalarchitecture.domain.vo.Id;
import com.tutorial.hexagonalarchitecture.infrastructure.adapter.output.data.NoteData;
import com.tutorial.hexagonalarchitecture.infrastructure.adapter.output.mapper.NoteMapper;
import com.tutorial.hexagonalarchitecture.infrastructure.adapter.output.repository.NoteRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;


@Component
public class NoteOuputAdpter implements NoteOutputPort {

    private final NoteRepository noteRepository;

    public NoteOuputAdpter(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    @Override
    public void persistNote(Note note) {
        var noteData = NoteMapper.noteToNoteData(note);
        var persistedNoteData = noteRepository.save(noteData);
        NoteMapper.noteDataToNote(persistedNoteData);
    }

    @Override
    public void updateNote(Id id, Note note) {
        boolean noteDataExisted = noteRepository.existsById(id.toString());
        if (noteDataExisted) {
            NoteData noteData = NoteMapper.noteToNoteData(note);
            noteRepository.save(noteData);
        }

    }

    @Override
    public void deleteNote(Id id) {
        if (noteRepository.existsById(id.toString())) {
            NoteData noteData = noteRepository.findById(id.toString()).orElseThrow(() -> new EntityNotFoundException("note not found"));
            noteRepository.delete(noteData);
        }

    }

    @Override
    public List<Note> getNotes() {

        List<NoteData> notes = noteRepository.findAll();

        List<Note> noteList = new ArrayList<>();

        notes.forEach(note -> {
            noteList.add(NoteMapper.noteDataToNote(note));
        });
        return noteList;
    }
}
