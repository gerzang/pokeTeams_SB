package com.poketeams.backend.dto.response;

import java.util.List;

public record TeamPokemonResponse(
        Long id,
        Integer pokemonId,
        String name,
        String sprite,
        List<String> types,
        List<String> moves
) {

}
