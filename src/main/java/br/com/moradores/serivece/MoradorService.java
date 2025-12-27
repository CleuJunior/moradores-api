package br.com.moradores.serivece;

import br.com.moradores.dto.request.MoradorRequest;
import br.com.moradores.dto.response.MoradorResponse;
import br.com.moradores.entities.Morador;
import br.com.moradores.repository.MoradorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MoradorService {

    private final MoradorRepository repository;

    public List<MoradorResponse> findAllMoradores() {
        return repository.getAll()
                .stream()
                .map(MoradorResponse::of)
                .toList();
    }

    public MoradorResponse saveMorador(MoradorRequest request) {
        var morador = repository.save(
                new Morador(request.firstName(), request.lastName())
        );

        return MoradorResponse.of(morador);
    }
}
