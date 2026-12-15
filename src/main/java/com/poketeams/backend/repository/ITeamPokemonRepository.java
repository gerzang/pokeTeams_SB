package com.poketeams.backend.repository;

import com.poketeams.backend.entity.TeamPokemon;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ITeamPokemonRepository extends JpaRepository<TeamPokemon, Long> {
}
