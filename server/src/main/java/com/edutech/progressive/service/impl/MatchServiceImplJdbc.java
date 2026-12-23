package com.edutech.progressive.service.impl;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.edutech.progressive.dao.MatchDAO;
import com.edutech.progressive.entity.Match;
import com.edutech.progressive.service.MatchService;

public class MatchServiceImplJdbc implements  MatchService {
    private MatchDAO matchDAO;
    

    public MatchServiceImplJdbc(MatchDAO matchDAO) {
        this.matchDAO = matchDAO;
    }

    @Override
    public Integer addMatch(Match match)throws SQLException {
        // TODO Auto-generated method stub
        return  matchDAO.addMatch(match);
    }

    @Override
    public void deleteMatch(int matchId)throws SQLException {
        // TODO Auto-generated method stub
        matchDAO.deleteMatch(matchId);
        
    }

    @Override
    public List<Match> getAllMatches()throws SQLException {
        // TODO Auto-generated method stub
        return matchDAO.getAllMatches();
    }

    @Override
    public Match getMatchById(int matchId)throws SQLException {
        // TODO Auto-generated method stub
        return matchDAO.getMatchById(matchId);
    }

    @Override
    public void updateMatch(Match match)throws SQLException {
        // TODO Auto-generated method stub
        matchDAO.updateMatch(match);
        
    }
       
}