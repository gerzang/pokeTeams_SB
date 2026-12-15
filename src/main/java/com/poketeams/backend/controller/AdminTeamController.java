package com.poketeams.backend.controller;

import com.poketeams.backend.dto.response.TeamResponse;
import com.poketeams.backend.service.TeamService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/admin/teams")
@RequiredArgsConstructor
public class AdminTeamController {

    private final TeamService teamService;

    @GetMapping
    public ResponseEntity<List<TeamResponse>> getAllTeamsForAdmin() {
        return ResponseEntity.ok(teamService.getAllTeamsForAdmin());
    }
}
