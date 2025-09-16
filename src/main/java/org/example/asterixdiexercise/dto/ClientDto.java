package org.example.asterixdiexercise.dto;

import java.util.List;

public record ClientDto(String username,
                        List<String> characters) {
}
