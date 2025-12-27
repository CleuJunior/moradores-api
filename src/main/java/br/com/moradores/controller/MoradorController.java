package br.com.moradores.controller;

import br.com.moradores.dto.request.MoradorRequest;
import br.com.moradores.dto.response.MoradorResponse;
import br.com.moradores.serivece.MoradorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(value = "/api/v1/moradores")
@RequiredArgsConstructor
public class MoradorController {

    private final MoradorService service;

    @GetMapping
    public ResponseEntity<List<MoradorResponse>> listMoradores() {
        return ResponseEntity.status(HttpStatus.OK).body(service.findAllMoradores());
    }

    @PostMapping
    public ResponseEntity<MoradorResponse> createMorador(@RequestBody MoradorRequest request) {
        var response = service.saveMorador(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
