package com.edutech.progressive.service.impl;

import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.edutech.progressive.entity.Team;
import com.edutech.progressive.repository.CricketerRepository;
import com.edutech.progressive.repository.MatchRepository;
import com.edutech.progressive.repository.TeamRepository;
import com.edutech.progressive.repository.TicketBookingRepository;
import com.edutech.progressive.service.TeamService;

import com.edutech.progressive.exception.TeamDoesNotExistException;
import com.edutech.progressive.exception.TeamAlreadyExistsException;

@Service
public class TeamServiceImplJpa implements TeamService {

    @Autowired
private TicketBookingRepository ticketBookingRepository;

@Autowired
private MatchRepository matchRepository;

    @Autowired
    private CricketerRepository cricketerRepository;

    private TeamRepository teamRepository;

    @Autowired
    public TeamServiceImplJpa(TeamRepository teamRepository) {
        this.teamRepository = teamRepository;
    }

    @Override
    public List<Team> getAllTeams() throws SQLException {
        return teamRepository.findAll();
    }

    @Override
    public int addTeam(Team team) throws SQLException {

        Team existingTeam =
                teamRepository.findByTeamName(team.getTeamName());

        if (existingTeam != null) {
            throw new TeamAlreadyExistsException(
                    "Team already exists");
        }

        Team savedTeam = teamRepository.save(team);

        return savedTeam.getTeamId();
    }

    @Override
    public List<Team> getAllTeamsSortedByName() throws SQLException {

        List<Team> teams =
                new ArrayList<>(teamRepository.findAll());

        teams.sort((t1, t2) ->
                t1.getTeamName().compareTo(t2.getTeamName()));

        return teams;
    }

@Override
public Team getTeamById(int teamId) throws SQLException {

    // System.out.println("Searching team ID: " + teamId);

    // Team team = teamRepository.findById(teamId).orElse(null);

    // System.out.println("Team found: " + team);

    // if (team == null) {
    //     throw new TeamDoesNotExistException("Team does not exist");
    // }

    // return team;

    if(teamRepository.existsById(teamId)){
      return teamRepository.findByTeamId(teamId);

    }
       throw new TeamDoesNotExistException("");
    
}
    @Override
    public void updateTeam(Team team) throws SQLException {

        Team existingTeam =
                teamRepository.findByTeamName(team.getTeamName());

        if (existingTeam != null &&
                existingTeam.getTeamId() != team.getTeamId()) {

            throw new TeamAlreadyExistsException(
                    "Team already exists");
        }

        teamRepository.save(team);
    }

    @Override
@Transactional
public void deleteTeam(int teamId) throws SQLException {

    ticketBookingRepository.deleteByTeamId(teamId);

    cricketerRepository.deleteByTeamId(teamId);

    teamRepository.deleteById(teamId);
}
}