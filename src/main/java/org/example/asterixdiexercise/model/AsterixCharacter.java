package org.example.asterixdiexercise.model;

import lombok.With;

@With
public record AsterixCharacter(String id, String name, String role, String species, int age) {
}
