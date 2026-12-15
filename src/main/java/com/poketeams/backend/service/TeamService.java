package com.poketeams.backend.service;

import com.poketeams.backend.dto.request.TeamPokemonRequest;
import com.poketeams.backend.dto.request.TeamRequest;
import com.poketeams.backend.dto.response.TeamPokemonResponse;
import com.poketeams.backend.dto.response.TeamResponse;
import com.poketeams.backend.entity.Role;
import com.poketeams.backend.entity.Team;
import com.poketeams.backend.entity.TeamPokemon;
import com.poketeams.backend.entity.User;
import com.poketeams.backend.repository.ITeamRepository;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TeamService {
    private final ITeamRepository teamRepository;

    private static final int MAX_TEAM_SIZE = 6;

    private TeamPokemon toEntity(TeamPokemonRequest req) {
        return TeamPokemon.builder()
                .pokemonId(req.pokemonId())
                .name(req.name())
                .sprite(req.sprite())
                .types(req.types() != null ? new ArrayList<>(req.types()) : new ArrayList<>())
                .moves(req.moves() != null ? new ArrayList<>(req.moves()) : new ArrayList<>())
                .build();
    }

    private TeamResponse toTeamResponse(Team team) {
        List<TeamPokemonResponse> pokemons = team.getPokemonTeam().stream().map(
                p -> new TeamPokemonResponse(p.getId(),
                        p.getPokemonId(),
                        p.getName(),
                        p.getSprite(),
                        p.getTypes(),
                        p.getMoves()))
                .toList();
        return new TeamResponse(team.getId(), team.getName(), team.getCreatedAt(), pokemons,
                team.getUser().getUsername());

    }

    private void validateOwnership(Team team, User currentUser) {
        if (!team.getUser().getId().equals(currentUser.getId())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You don't have permission to access this team");
        }
    }

    @Transactional
    public TeamResponse createTeam(TeamRequest request, User currentUser) {
        if (request.pokemons() != null && request.pokemons().size() > MAX_TEAM_SIZE) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Too many pokemons");
        }
        Team team = Team.builder()
                .name(request.name())
                .user(currentUser)
                .build();
        if (request.pokemons() != null)
            request.pokemons().forEach(c -> team.addPokemon(toEntity(c)));
        return toTeamResponse(teamRepository.save(team));
    }

    @Transactional(readOnly = true)
    public List<TeamResponse> getAllTeams(User currentUser) {
        return teamRepository.findByUserId(currentUser.getId()).stream().map(this::toTeamResponse).toList();
    }

    @Transactional(readOnly = true)
    public TeamResponse getTeamById(Long id,  User currentUser) {
        Team team = teamRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Team not found"));
        if(currentUser.getRole() != Role.ROLE_ADMIN){
            validateOwnership(team, currentUser);
        }
        return toTeamResponse(team);
    }

    @Transactional
    public TeamResponse updateTeam(Long id, TeamRequest req, User currentUser) {
        if (req.pokemons() != null && req.pokemons().size() > MAX_TEAM_SIZE) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Too many pokemons");
        }
        Team team = teamRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Team not found"));
        validateOwnership(team, currentUser);
        team.setName(req.name());
        team.getPokemonTeam().clear();
        if (req.pokemons() != null)
            req.pokemons().forEach(
                    c -> team.addPokemon(toEntity(c)));
        return toTeamResponse(teamRepository.save(team));
    }

    @Transactional
    public TeamResponse addPokemonToTeam(Long id, TeamPokemonRequest req, User currentUser) {
        Team team = teamRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Team not found"));
        validateOwnership(team, currentUser);

        if (team.getPokemonTeam().size() >= MAX_TEAM_SIZE)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Team already has 6 pokemons");

        team.addPokemon(toEntity(req));
        teamRepository.save(team);
        return toTeamResponse(teamRepository.saveAndFlush(team));
    }

    @Transactional
    public void deleteTeam(Long id, User currentUser) {
        Team team = teamRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Team not found"));
        validateOwnership(team, currentUser);
        teamRepository.delete(team);
    }

    @Transactional(readOnly = true)
    public List<TeamResponse> getAllTeamsForAdmin(){
        return teamRepository.findAll().stream().map(this::toTeamResponse).toList();
    }
}
