package com.poketeams.backend.dto;

import java.util.List;

public record PokemonResponse(
        Integer id,
        String name,
        String sprite,
        List<String> types,
        List<String> moves
) {
}
