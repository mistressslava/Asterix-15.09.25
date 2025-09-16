package org.example.asterixdiexercise.repository;

import org.example.asterixdiexercise.model.AsterixCharacter;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AsterixRepo extends MongoRepository<AsterixCharacter, String> {

    AsterixCharacter getCharacterById(String id);

    AsterixCharacter findByName(String name);

    AsterixCharacter findAllBySpecies(String species);

    List<AsterixCharacter> findBySpecies(String species);

    List<AsterixCharacter> findByRole(String role);
}
