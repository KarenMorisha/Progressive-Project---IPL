package com.edutech.progressive.controller;

import com.edutech.progressive.entity.Team;
import com.edutech.progressive.service.impl.TeamServiceImplArraylist;
import com.edutech.progressive.service.impl.TeamServiceImplJpa;

import com.edutech.progressive.exception.TeamDoesNotExistException;
import com.edutech.progressive.exception.TeamAlreadyExistsException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RestController
public class TeamController {

    @Autowired
    private TeamServiceImplJpa teamServiceJpa;

    @Autowired
    private TeamServiceImplArraylist teamServiceArraylist;

    @GetMapping("/team")
    public ResponseEntity<List<Team>> getAllTeams() {

        try {
            return ResponseEntity.ok(
                    teamServiceJpa.getAllTeams());

        } catch (Exception e) {
            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/team/{teamId}")
    public ResponseEntity<?> getTeamById(
            @PathVariable int teamId) {

        try {
            return ResponseEntity.ok(
                    teamServiceJpa.getTeamById(teamId));

        } catch (TeamDoesNotExistException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());

        } catch (Exception e) {
            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/team/fromArrayList")
    public ResponseEntity<List<Team>> getAllTeamsFromArrayList() {

        return ResponseEntity.ok(
                teamServiceArraylist.getAllTeams());
    }

    @GetMapping("/team/fromArrayList/sorted")
    public ResponseEntity<List<Team>>
            getAllTeamsSortedByNameFromArrayList() {

        return ResponseEntity.ok(
                teamServiceArraylist.getAllTeamsSortedByName());
    }

    @PostMapping("/team")
    public ResponseEntity<?> addTeam(@RequestBody Team team) {

        try {
            int id = teamServiceJpa.addTeam(team);

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(id);

        } catch (TeamAlreadyExistsException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());

        } catch (Exception e) {
            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/team/toArrayList")
    public ResponseEntity<Integer> addTeamToArrayList(
            @RequestBody Team team) {

        int id = teamServiceArraylist.addTeam(team);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(id);
    }

    @PutMapping("/team/{teamId}")
    public ResponseEntity<?> updateTeam(
            @PathVariable int teamId,
            @RequestBody Team team) {

        try {
            team.setTeamId(teamId);

            teamServiceJpa.updateTeam(team);

            return ResponseEntity.ok().build();

        } catch (TeamAlreadyExistsException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());

        } catch (Exception e) {
            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @DeleteMapping("/team/{teamId}")
    public ResponseEntity<Void> deleteTeam(
            @PathVariable int teamId) {

        try {
            teamServiceJpa.deleteTeam(teamId);

            return ResponseEntity.noContent().build();

        } catch (Exception e) {
            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}