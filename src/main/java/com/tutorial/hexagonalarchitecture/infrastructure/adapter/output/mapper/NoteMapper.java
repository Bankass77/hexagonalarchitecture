package com.tutorial.hexagonalarchitecture.infrastructure.adapter.output.mapper;

import com.tutorial.hexagonalarchitecture.domain.entity.Note;
import com.tutorial.hexagonalarchitecture.domain.vo.Id;
import com.tutorial.hexagonalarchitecture.domain.vo.Title;
import com.tutorial.hexagonalarchitecture.infrastructure.adapter.input.rest.NoteResponse;
import com.tutorial.hexagonalarchitecture.infrastructure.adapter.output.data.NoteData;

public class NoteMapper {

    public static Note noteDataToNote(NoteData noteData) {

        return Note.of(Id.withId(noteData.getId()), Title.of(noteData.getTitle()), noteData.getContent(), noteData.getCreationTime());
    }


    public static NoteData noteToNoteData(Note note) {

        return NoteData
                .builder()
                .id(note.getId().toString())
                .title(note.getTitle().getName())
                .content(note.getContent())
                .creationTime(note.getCreationTime())
                .build();
    }

    public static NoteResponse noteToNoteResponse(Note note) {
        return new NoteResponse(
                note.getId().toString(),
                note.getTitle().getName(),
                note.getContent(),
                note.getCreationTime().toString()
        );
    }
}
