package com.tutorial.hexagonalarchitecture.infrastructure.adapter.output.data;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.time.Instant;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "notes")
public class NoteData {

    @Id
    private String id;

    private String title;
    private String content;
    private Instant creationTime;
}
