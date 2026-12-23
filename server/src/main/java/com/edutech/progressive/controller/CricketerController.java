package com.edutech.progressive.controller;

import com.edutech.progressive.entity.Cricketer;
import com.edutech.progressive.service.CricketerService;

import com.edutech.progressive.exception.TeamCricketerLimitExceededException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.sql.SQLException;

@RestController
@RequestMapping("/cricketer")
public class CricketerController {

    @Autowired
    private CricketerService cricketerService;

    @GetMapping
    public ResponseEntity<List<Cricketer>> getAllCricketers() {

        try {
            return ResponseEntity.ok(
                    cricketerService.getAllCricketers());

        } catch (SQLException e) {
            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{cricketerId}")
    public ResponseEntity<Cricketer> getCricketerById(
            @PathVariable int cricketerId) {

        try {
            return ResponseEntity.ok(
                    cricketerService.getCricketerById(cricketerId));

        } catch (SQLException e) {
            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping
    public ResponseEntity<?> addCricketer(
            @RequestBody Cricketer cricketer) {

        try {
            Integer id =
                    cricketerService.addCricketer(cricketer);

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(id);

        } catch (TeamCricketerLimitExceededException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());

        } catch (Exception e) {
            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/{cricketerId}")
    public ResponseEntity<Void> updateCricketer(
            @PathVariable int cricketerId,
            @RequestBody Cricketer cricketer) {

        try {
            cricketer.setCricketerId(cricketerId);

            cricketerService.updateCricketer(cricketer);

            return ResponseEntity.ok().build();

        } catch (TeamCricketerLimitExceededException e) {
            return ResponseEntity.status(
                    HttpStatus.BAD_REQUEST).build();

        } catch (SQLException e) {
            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @DeleteMapping("/{cricketerId}")
    public ResponseEntity<Void> deleteCricketer(
            @PathVariable int cricketerId) {

        try {
            cricketerService.deleteCricketer(cricketerId);

            return ResponseEntity.noContent().build();

        } catch (SQLException e) {
            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/team/{teamId}")
    public ResponseEntity<List<Cricketer>> getCricketersByTeam(
            @PathVariable int teamId) {

        try {
            return ResponseEntity.ok(
                    cricketerService.getCricketersByTeam(teamId));

        } catch (Exception e) {
            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}