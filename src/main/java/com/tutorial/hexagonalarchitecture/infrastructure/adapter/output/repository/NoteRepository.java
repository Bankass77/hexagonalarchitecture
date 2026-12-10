package com.tutorial.hexagonalarchitecture.infrastructure.adapter.output.repository;

import com.tutorial.hexagonalarchitecture.infrastructure.adapter.output.data.NoteData;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NoteRepository  extends JpaRepository<NoteData, String> {

}
