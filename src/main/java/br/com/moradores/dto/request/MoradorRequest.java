package br.com.moradores.dto.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record MoradorRequest(String firstName, String lastName) {
}
