package com.poketeams.backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "team_pokemons")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TeamPokemon {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private Integer pokemonId;

    @Column(nullable = false)
    private String name;
    private String sprite;

    @ElementCollection()
    @CollectionTable(name = "team_pokemon_types", joinColumns = @JoinColumn(name = "team_pokemon_id"))
    @Column(name = "type_name")

    private List<String> types;
    @ElementCollection
    @CollectionTable(name = "team_pokemon_moves", joinColumns = @JoinColumn(name = "team_pokemon_id"))
    @Column(name = "move_name")
    private List<String> moves;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "team_id", nullable = false)
    private Team team;

}
