package com.poketeams.backend.controller;

import com.poketeams.backend.dto.PokemonResponse;
import com.poketeams.backend.service.PokemonService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pokemon")
@RequiredArgsConstructor
@Slf4j
public class PokemonController {
    private final PokemonService pokemonService;

    @GetMapping("/{nameOrId}")
    public ResponseEntity<PokemonResponse> getPokemon(@PathVariable String nameOrId) {

        return ResponseEntity.ok(pokemonService.getPokemon(nameOrId));

    }
}
