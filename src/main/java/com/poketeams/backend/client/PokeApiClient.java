package com.poketeams.backend.client;

import com.poketeams.backend.dto.PokeApiPokemonDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
@RequiredArgsConstructor
public class PokeApiClient {
    private final RestClient pokeApiClient;

   public PokeApiPokemonDto getPokemon(String nameOrId) {
       return pokeApiClient.get().uri("/pokemon/{nameOrId}",    nameOrId.trim().toLowerCase())
               .retrieve().body(PokeApiPokemonDto.class);
   }
}
