// package com.edutech.progressive.service.impl;

// import java.util.ArrayList;
// import java.util.List;

// import com.edutech.progressive.entity.Team;
// import com.edutech.progressive.service.TeamService;

// public class TeamServiceImplJdbc  implements TeamService{

//     @Override
//     public int addTeam(Team team) {
//         // TODO Auto-generated method stub
//         return -1;
//     }

//     @Override
//     public void deleteTeam(int teamId) {
//         // TODO Auto-generated method stub
        
//     }

//     @Override
//     public List<Team> getAllTeams() {
//         // TODO Auto-generated method stub
//         return new ArrayList<>();
//     }

//     @Override
//     public List<Team> getAllTeamsSortedByName() {
//         // TODO Auto-generated method stub
//         return new ArrayList<>();
//     }

   
//     public Team getTeamById(int teamId) {
//         // TODO Auto-generated method stub
//         return null;
//     }

//     @Override
//     public void updateTeam(Team team) {
//         // TODO Auto-generated method stub
        
//     }




// }

package com.edutech.progressive.service.impl;

import java.sql.SQLException;
import java.util.Collections;
import java.util.List;

import com.edutech.progressive.dao.TeamDAO;
import com.edutech.progressive.dao.TeamDAOImpl;
import com.edutech.progressive.entity.Team;
import com.edutech.progressive.service.TeamService;

public class TeamServiceImplJdbc implements TeamService {

    private TeamDAO teamDAO;

    /*
     * REQUIRED by DaySevenTest:
     * new TeamServiceImplJdbc(teamDAO)
     */
    public TeamServiceImplJdbc(TeamDAO teamDAO) {
        this.teamDAO = teamDAO;
    }

    /*
     * Keep this only if another part of the application creates
     * TeamServiceImplJdbc without passing a DAO.
     */
    // public TeamServiceImplJdbc() {
    //     this.teamDAO = new TeamDAOImpl();
    // }

    @Override
    public int addTeam(Team team) throws SQLException {
        return teamDAO.addTeam(team);
    }

    @Override
    public List<Team> getAllTeams() throws SQLException {
        return teamDAO.getAllTeams();
    }

    @Override
    public List<Team> getAllTeamsSortedByName() throws SQLException {
        List<Team> teams = teamDAO.getAllTeams();

        /*
         * Team already implements Comparable<Team> based on team name,
         * as confirmed by your earlier passed tests.
         */
        Collections.sort(teams);

        return teams;
    }

    @Override
    public Team getTeamById(int teamId) throws SQLException {
        return teamDAO.getTeamById(teamId);
    }

    @Override
    public void updateTeam(Team team) throws SQLException {
        teamDAO.updateTeam(team);
    }

    @Override
    public void deleteTeam(int teamId) throws SQLException {
        teamDAO.deleteTeam(teamId);
    }
}