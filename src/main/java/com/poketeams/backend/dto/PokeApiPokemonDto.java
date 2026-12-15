package com.poketeams.backend.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record PokeApiPokemonDto(
        Integer id,
        String name,
        Sprite sprites,
        List<MoveSlot> moves,
        List<TypeSlot> types
) {
    public record Sprite(@JsonProperty("front_default") String frontDefault) {}
    public record MoveSlot(MoveInfo move) {}
    public record MoveInfo(String name) {}
    public record TypeSlot(TypeInfo type) {}
    public record TypeInfo(String name) {}
}

