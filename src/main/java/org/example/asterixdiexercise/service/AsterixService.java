package org.example.asterixdiexercise.service;

import org.example.asterixdiexercise.dto.CharacterDto;
import org.example.asterixdiexercise.model.AsterixCharacter;
import org.example.asterixdiexercise.repository.AsterixRepo;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

@Service
public class AsterixService {
    private final AsterixRepo repo;

    public AsterixService(AsterixRepo repo) {
        this.repo = repo;
    }

    public List<AsterixCharacter> getAllCharacters() {
        return repo.findAll();
    }

    public AsterixCharacter getCharacterById(String id) {
        return repo.findById(id).orElseThrow(()-> new NoSuchElementException("Ooooops"));
    }

    public AsterixCharacter getCharacterByName(String name) {
        return repo.findByName(name);
    }

    public AsterixCharacter getCharacterBySpecies(String species) {
        return repo.findAllBySpecies(species);
    }

    public double getAverageAgeByRole(String role) {
        return repo.findByRole(role).stream()
                .mapToInt(AsterixCharacter::age)
                .average()
                .orElse(-1);
    }

    public double getAverageAgeBySpecies(String species) {
        return repo.findBySpecies(species).stream()
                .mapToInt(AsterixCharacter::age)
                .average()
                .orElse(-1);
    }

    public AsterixCharacter addCharacter(CharacterDto characterDto) {
        return new AsterixCharacter(
                UUID.randomUUID().toString(),
                characterDto.name(),
                characterDto.role(),
                characterDto.species(),
                characterDto.age());
    }

    public AsterixCharacter updateCharacter(String id, AsterixCharacter character) {
        AsterixCharacter oldData = repo.findById(id).orElse(null);
        if (oldData != null) {
            repo.save(oldData
                    .withAge(character.age())
                    .withName(character.name())
                    .withSpecies(character.species())
                    .withRole(character.role()));
        }
        return character;
    }

    public void deleteCharacterById(String id) {
        repo.deleteById(id);
    }
}
