package com.poketeams.backend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record TeamPokemonRequest (
        @NotNull
        Integer pokemonId,
        @NotBlank
        String name,
        String sprite,
        @NotEmpty
        List<String> types,
        @Size(max = 4)
        List<String> moves
) {

}
