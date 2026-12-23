package com.edutech.progressive.controller;
 
import com.edutech.progressive.entity.Vote;
import com.edutech.progressive.service.VoteService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.AutoConfigureOrder;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.edutech.progressive.entity.Vote;
import com.edutech.progressive.service.VoteService;

import java.util.List;
import java.util.Map;
 
@RestController 
@RequestMapping ("/vote")
public class VoteController {
    @Autowired 
    private VoteService voteService;
    @GetMapping 
    public ResponseEntity<List<Vote>> getAllVotes() {
        return ResponseEntity.ok(voteService.getAllVotes());
    }
    @PostMapping 
    public ResponseEntity<Integer> createVote(Vote vote) {
        return ResponseEntity.status(201).body(voteService.createVote(vote));
    }
 
    // Each key (k) represents a category (categories - “Team”, “Batsman”, “Bowler”, “All-rounder” and “Wicketkeeper”)
    // and each value (v) represents the total number of votes for that category.
    @GetMapping ("/count")
    public ResponseEntity<Map<String, Long>> getVotesCountOfAllCategories() {
        return ResponseEntity.ok(voteService.getVotesCountOfAllCategories());
    }
}
