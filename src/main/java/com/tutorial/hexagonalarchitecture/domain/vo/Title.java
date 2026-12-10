package com.tutorial.hexagonalarchitecture.domain.vo;

import lombok.Getter;

@Getter
public class Title {

    private final String name;
    private static final int MAX_TITLE_LENGTH = 120;

    private Title(String name) {
        if (name.length() > MAX_TITLE_LENGTH) {
            throw new IllegalArgumentException("Title name exceeds maximum character limit " + MAX_TITLE_LENGTH);
        }

        this.name = name;
    }

    public static Title of(String name) {
        return new Title(name);
    }

    @Override
    public String toString() {
        return name;
    }
}
