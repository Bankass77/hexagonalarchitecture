package com.tutorial.hexagonalarchicture.infrastructure.adapter.output.repository;

import com.tutorial.hexagonalarchicture.infrastructure.adapter.output.data.NoteData;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NoteRepository  extends JpaRepository<NoteData, String> {

}
