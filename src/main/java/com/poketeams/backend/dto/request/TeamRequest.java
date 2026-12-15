package com.poketeams.backend.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.List;

public record TeamRequest (
        @NotBlank
        String name,


        @Size(max = 6)
        @Valid
        List<TeamPokemonRequest> pokemons
) {

}
