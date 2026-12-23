package com.edutech.progressive.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.edutech.progressive.entity.Team;
// import your DatabaseConnectionManager here

public class TeamDAOImpl implements TeamDAO {
    private Connection connection;
    

    public TeamDAOImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public int addTeam(Team team) throws SQLException {

        String sql = "INSERT INTO team " +
                     "(team_name, location, owner_name, establishment_year) " +
                     "VALUES (?, ?, ?, ?)";

        try (
             PreparedStatement ps = connection.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, team.getTeamName());
            ps.setString(2, team.getLocation());
            ps.setString(3, team.getOwnerName());
            ps.setInt(4, team.getEstablishmentYear());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }

        return -1;
    }

    @Override
    public Team getTeamById(int teamId) throws SQLException {

        String sql =
            "SELECT team_id, team_name, location, owner_name, establishment_year " +
            "FROM team WHERE team_id = ?";

        try (
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, teamId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Team team = new Team();

                    team.setTeamId(rs.getInt("team_id"));
                    team.setTeamName(rs.getString("team_name"));
                    team.setLocation(rs.getString("location"));
                    team.setOwnerName(rs.getString("owner_name"));
                    team.setEstablishmentYear(
                        rs.getInt("establishment_year")
                    );

                    return team;
                }
            }
        }

        return null;
    }

    @Override
    public void updateTeam(Team team) throws SQLException {

        String sql =
            "UPDATE team SET team_name = ?, location = ?, " +
            "owner_name = ?, establishment_year = ? " +
            "WHERE team_id = ?";

        try (
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, team.getTeamName());
            ps.setString(2, team.getLocation());
            ps.setString(3, team.getOwnerName());
            ps.setInt(4, team.getEstablishmentYear());
            ps.setInt(5, team.getTeamId());

            ps.executeUpdate();
        }
    }

    @Override
    public void deleteTeam(int teamId) throws SQLException {

        String sql = "DELETE FROM team WHERE team_id = ?";

        try (
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, teamId);
            ps.executeUpdate();
        }
    }

    @Override
    public List<Team> getAllTeams() throws SQLException {

        List<Team> teams = new ArrayList<>();

        String sql =
            "SELECT team_id, team_name, location, owner_name, establishment_year " +
            "FROM team";

        try (
             PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Team team = new Team();

                team.setTeamId(rs.getInt("team_id"));
                team.setTeamName(rs.getString("team_name"));
                team.setLocation(rs.getString("location"));
                team.setOwnerName(rs.getString("owner_name"));
                team.setEstablishmentYear(
                    rs.getInt("establishment_year")
                );

                teams.add(team);
            }
        }

        return teams;
    }
}