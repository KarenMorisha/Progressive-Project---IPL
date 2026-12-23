package com.edutech.progressive.service.impl;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.edutech.progressive.entity.Cricketer;
import com.edutech.progressive.repository.CricketerRepository;
import com.edutech.progressive.service.CricketerService;

import com.edutech.progressive.exception.TeamCricketerLimitExceededException;

@Service
public class CricketerServiceImplJpa implements CricketerService {

    private CricketerRepository cricketerRepository;

    @Autowired
    public CricketerServiceImplJpa(
            CricketerRepository cricketerRepository) {

        this.cricketerRepository = cricketerRepository;
    }

    @Override
    public List<Cricketer> getAllCricketers() throws SQLException {

        return cricketerRepository.findAll();
    }

    @Override
    public Integer addCricketer(Cricketer cricketer)
            throws SQLException {

        int teamId = cricketer.getTeam().getTeamId();

        long count =
                cricketerRepository.countByTeam_TeamId(teamId);

        if (count >= 11) {
            throw new TeamCricketerLimitExceededException(
                    "Team cricketer limit exceeded");
        }

        Cricketer savedCricketer =
                cricketerRepository.save(cricketer);

        return savedCricketer.getCricketerId();
    }

    @Override
    public List<Cricketer> getAllCricketersSortedByExperience()
            throws SQLException {

        List<Cricketer> cricketers =
                new ArrayList<>(cricketerRepository.findAll());

        cricketers.sort(
                Comparator.comparing(Cricketer::getExperience));

        return cricketers;
    }

    @Override
    public void updateCricketer(Cricketer cricketer)
            throws SQLException {

        Cricketer existingCricketer =
                cricketerRepository.findByCricketerId(
                        cricketer.getCricketerId());

        int newTeamId = cricketer.getTeam().getTeamId();

        if (existingCricketer != null) {

            int oldTeamId =
                    existingCricketer.getTeam().getTeamId();

            if (oldTeamId != newTeamId) {

                long count =
                        cricketerRepository.countByTeam_TeamId(
                                newTeamId);

                if (count >= 11) {
                    throw new TeamCricketerLimitExceededException(
                            "Team cricketer limit exceeded");
                }
            }
        }

        cricketerRepository.save(cricketer);
    }

    @Override
    public void deleteCricketer(int cricketerId)
            throws SQLException {

        cricketerRepository.deleteById(cricketerId);
    }

    @Override
    public Cricketer getCricketerById(int cricketerId)
            throws SQLException {

        return cricketerRepository.findByCricketerId(cricketerId);
    }

    @Override
    public List<Cricketer> getCricketersByTeam(int teamId) {

        return cricketerRepository.findByTeam_TeamId(teamId);
    }
}