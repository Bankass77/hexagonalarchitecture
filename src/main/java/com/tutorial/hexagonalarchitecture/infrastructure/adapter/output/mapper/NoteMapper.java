package com.tutorial.hexagonalarchicture.infrastructure.adapter.output.mapper;

import com.tutorial.hexagonalarchicture.domain.entity.Note;
import com.tutorial.hexagonalarchicture.domain.vo.Id;
import com.tutorial.hexagonalarchicture.domain.vo.Title;
import com.tutorial.hexagonalarchicture.infrastructure.adapter.output.data.NoteData;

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
}
