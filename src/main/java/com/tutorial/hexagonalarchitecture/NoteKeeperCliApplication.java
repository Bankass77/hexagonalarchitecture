package com.tutorial.hexagonalarchitecture;

import com.tutorial.hexagonalarchitecture.infrastructure.adapter.input.cli.NoteCliAdapter;
import org.apache.tomcat.util.http.InvalidParameterException;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnNotWebApplication;
import org.springframework.stereotype.Component;

import java.util.Scanner;
@Component
@ConditionalOnNotWebApplication
public class NoteKeeperCliApplication implements CommandLineRunner {

    private final NoteCliAdapter noteCliAdapter;

    public NoteKeeperCliApplication(NoteCliAdapter noteCliAdapter) {
        this.noteCliAdapter = noteCliAdapter;
    }

    @Override
    public void run(String... args) throws Exception {

    var operation= args[0];
    Scanner scanner = new Scanner(System.in);
    switch (operation) {

        case "createNote" -> noteCliAdapter.createNote(scanner);
        case "printNotes" -> noteCliAdapter.printNotes();
        default -> throw  new InvalidParameterException("The supported operation are : createNote, printNotes ");
    }
    }
}
