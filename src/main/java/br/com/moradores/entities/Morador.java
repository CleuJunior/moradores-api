package br.com.moradores.entities;

import lombok.Data;

import java.util.UUID;

@Data
public class Morador {
    private UUID id;
    private String firstName;
    private String lastName;

    public Morador() {
        this.id = UUID.randomUUID();
    }

    public Morador(String firstName, String lastName) {
        this.id = UUID.randomUUID();
        this.firstName = firstName;
        this.lastName = lastName;
    }
}
