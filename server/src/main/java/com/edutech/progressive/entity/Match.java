package com.edutech.progressive.entity;

import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
@Entity (name="matches")
public class Match {
        @Id 
        @GeneratedValue 
        protected  int matchId;
        
        @Temporal (TemporalType.DATE)
        protected Date matchDate;
        protected String venue;
        protected String result;
        protected String status;
        @ManyToOne(cascade = CascadeType.MERGE)
        @JoinColumn(name = "first_team_id")
        protected Team firstTeam;

        @ManyToOne(cascade = CascadeType.MERGE)
        @JoinColumn(name = "second_team_id")
        protected Team secondTeam;

        @ManyToOne(cascade = CascadeType.MERGE)
        @JoinColumn(name = "winner_team_id")
        protected Team winnerTeam;
        public Match() {
        }
        public Match(int matchId, Team firstTeam, Team secondTeam, Date matchDate, String venue, String result,
                String status, Team winnerTeam) {
            this.matchId = matchId;
            this.firstTeam = firstTeam;
            this.secondTeam = secondTeam;
            this.matchDate = matchDate;
            this.venue = venue;
            this.result = result;
            this.status = status;
            this.winnerTeam = winnerTeam;
        }
        public int getMatchId() {
            return matchId;
        }
        public void setMatchId(int matchId) {
            this.matchId = matchId;
        }
        
        public Date getMatchDate() {
            return matchDate;
        }
        public void setMatchDate(Date matchDate) {
            this.matchDate = matchDate;
        }
        public String getVenue() {
            return venue;
        }
        public void setVenue(String venue) {
            this.venue = venue;
        }
        public String getResult() {
            return result;
        }
        public void setResult(String result) {
            this.result = result;
        }
        public String getStatus() {
            return status;
        }
        public void setStatus(String status) {
            this.status = status;
        }
        public Team getFirstTeam() {
    return firstTeam;
}

public void setFirstTeam(Team firstTeam) {
    this.firstTeam = firstTeam;
}

public Team getSecondTeam() {
    return secondTeam;
}

public void setSecondTeam(Team secondTeam) {
    this.secondTeam = secondTeam;
}

public Team getWinnerTeam() {
    return winnerTeam;
}

public void setWinnerTeam(Team winnerTeam) {
    this.winnerTeam = winnerTeam;
}

        



}