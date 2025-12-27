package br.com.moradores.repository;

import br.com.moradores.entities.Morador;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class MoradorRepository {

    private final List<Morador> moradores = new ArrayList<>();

    public Morador save(Morador morador) {
        this.moradores.add(morador);
        return morador;
    }

    public List<Morador> getAll() {
        return this.moradores;
    }
}
