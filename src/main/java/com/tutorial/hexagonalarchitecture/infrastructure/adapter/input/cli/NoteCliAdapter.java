package com.tutorial.hexagonalarchitecture.infrastructure.adapter.input.cli;


import com.tutorial.hexagonalarchitecture.application.usecases.NoteUseCase;
import com.tutorial.hexagonalarchitecture.domain.vo.Title;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

@Component
public class NoteCliAdapter {

    private final NoteUseCase noteUseCase;

    public NoteCliAdapter(NoteUseCase noteUseCase) {
        this.noteUseCase = noteUseCase;
    }

    public void createNote(Scanner requestParams) {
        var noteParams = stdinParams(requestParams);
        var title = noteParams.get("title");
        var content = noteParams.get("content");
        noteUseCase.createNote(Title.of(title), content);
    }

    private Map<String, String> stdinParams(Scanner requestParams) {

        Map<String, String> noteParams = new HashMap<>();
        System.out.print("Enter note title: ");
        var noteTitle = requestParams.next();
        noteParams.put("noteTitle", noteTitle);
        System.out.print("Enter note content: ");
        var noteContent = requestParams.next();
        noteParams.put("noteContent", noteContent);
        return noteParams;
    }

    public void printNotes() {
        noteUseCase.getNotes().forEach(System.out::println);
    }
}
