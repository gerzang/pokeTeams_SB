package com.poketeams.backend.service;

import com.poketeams.backend.client.PokeApiClient;
import com.poketeams.backend.dto.PokeApiPokemonDto;
import com.poketeams.backend.dto.PokemonResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PokemonService {

    private final PokeApiClient pokeApiClient;

    public PokemonResponse getPokemon(String nameOrId) {
        PokeApiPokemonDto pokemon = pokeApiClient.getPokemon(nameOrId);
        String sprite = pokemon.sprites() != null ? pokemon.sprites().frontDefault() : null;

        List<String> moves = pokemon.moves().stream().map(moveSlot -> moveSlot.move().name())
                .limit(4).toList();

        List<String> types = pokemon.types().stream().map(typeSlot -> typeSlot.type().name())
                .toList();

        return  new PokemonResponse(pokemon.id(), pokemon.name(), sprite, types, moves);

    }
}
