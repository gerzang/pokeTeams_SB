package com.poketeams.backend.controller;

import com.poketeams.backend.dto.request.TeamPokemonRequest;
import com.poketeams.backend.dto.request.TeamRequest;
import com.poketeams.backend.dto.response.TeamResponse;
import com.poketeams.backend.entity.User;
import com.poketeams.backend.service.TeamService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teams")
@RequiredArgsConstructor
public class TeamController {

    private final TeamService teamService;

    @PostMapping
    public ResponseEntity<TeamResponse> create(@Valid @RequestBody TeamRequest team,
                                               @AuthenticationPrincipal User currentUser) {
        return ResponseEntity.status(HttpStatus.CREATED).body(teamService.createTeam(team, currentUser));
    }

    @GetMapping
    public ResponseEntity<List<TeamResponse>> getAllTeams( @AuthenticationPrincipal User currentUser) {
        return ResponseEntity.ok(teamService.getAllTeams(currentUser));
    }

    @GetMapping("/{id}")
    public  ResponseEntity<TeamResponse> getTeamById(@PathVariable Long id,
                                                     @AuthenticationPrincipal User currentUser) {
        return  ResponseEntity.ok(teamService.getTeamById(id, currentUser));
    }

    @PutMapping("/{id}")
    public  ResponseEntity<TeamResponse> updateTeam(@PathVariable Long id,
                                                    @Valid @RequestBody TeamRequest team,
                                                    @AuthenticationPrincipal User currentUser) {
        return  ResponseEntity.ok(teamService.updateTeam(id, team, currentUser));
    }

    @PostMapping("/{id}/pokemons")
    public ResponseEntity<TeamResponse> addPokemonToTeam(@PathVariable Long id,
                                                         @Valid @RequestBody TeamPokemonRequest req,
                                                         @AuthenticationPrincipal User currentUser) {
        return ResponseEntity.ok(teamService.addPokemonToTeam(id, req,currentUser));
    }

    @DeleteMapping("/{id}")
    public  ResponseEntity<Void> deleteTeam(@PathVariable Long id,
                                            @AuthenticationPrincipal User currentUser) {
        teamService.deleteTeam(id, currentUser);
        return  ResponseEntity.noContent().build();
    }
}
