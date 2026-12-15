package com.poketeams.backend.dto.response;

import java.time.LocalDateTime;
import java.util.List;

public record TeamResponse(
                Long id,
                String name,
                LocalDateTime createdAt,
                List<TeamPokemonResponse> pokemons,
                String ownerUsername) {

}
