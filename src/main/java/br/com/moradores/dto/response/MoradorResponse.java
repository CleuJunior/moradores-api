package br.com.moradores.dto.response;

import br.com.moradores.entities.Morador;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.UUID;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record MoradorResponse(UUID id, String firstName, String lastName) {

    public static MoradorResponse of(Morador morador) {
        return new MoradorResponse(morador.getId(), morador.getFirstName(), morador.getLastName());
    }
}
