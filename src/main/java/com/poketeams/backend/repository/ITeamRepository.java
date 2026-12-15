package com.poketeams.backend.repository;

import com.poketeams.backend.entity.Team;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ITeamRepository extends JpaRepository<Team, Long> {
    List<Team> findByUserId(Long userId);
}
