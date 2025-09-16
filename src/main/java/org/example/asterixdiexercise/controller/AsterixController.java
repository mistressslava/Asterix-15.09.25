package org.example.asterixdiexercise.controller;

import org.example.asterixdiexercise.dto.CharacterDto;
import org.example.asterixdiexercise.model.AsterixCharacter;
import org.example.asterixdiexercise.service.AsterixService;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/api/asterix")
public class AsterixController {

    private final AsterixService service;

    public AsterixController(AsterixService service) {
        this.service = service;
    }

    @GetMapping
    public List<AsterixCharacter> getAllCharacters() {
        return service.getAllCharacters();
    }

    @GetMapping("/{id}")
    public AsterixCharacter getCharacterById(@PathVariable String id) {
        return service.getCharacterById(id);
    }

    @GetMapping("/names/{name}")
    public AsterixCharacter getCharacterByName(@PathVariable String name) {
        return service.getCharacterByName(name);
    }

    @GetMapping("/species/{species}")
    public AsterixCharacter getCharacterBySpecies(@PathVariable String species) {
        return service.getCharacterBySpecies(species);
    }

    @GetMapping("/averageAgeByRole/{role}")
    public double getAverageAgeByRole(@PathVariable String role) {
        return service.getAverageAgeByRole(role);
    }

    @GetMapping("/averageAgeBySpecies/{species}")
    public double getAverageAgeBySpecies(@PathVariable String species) {
        return service.getAverageAgeBySpecies(species);
    }

    @PostMapping
    public AsterixCharacter addCharacter(@RequestBody CharacterDto character) {
        return service.addCharacter(character);
    }

    @PutMapping("/{id}")
    public AsterixCharacter updateCharacter(@PathVariable String id, @RequestBody AsterixCharacter character) {
        return service.updateCharacter(id, character);
    }

    @DeleteMapping("/{id}")
    public void deleteCharacterById(@PathVariable String id) {
        service.deleteCharacterById(id);
    }
}
