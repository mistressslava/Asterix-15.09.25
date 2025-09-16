package org.example.asterixdiexercise.model;

import java.util.List;

public record Client(String username,
                     String password,
                     String address,
                     String mail,
                     List<String> characters) {
}
