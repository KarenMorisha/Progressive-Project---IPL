package com.edutech.progressive.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Transient;
@Entity 
public class Cricketer implements Comparable<Cricketer>{
    @Id 
    @GeneratedValue
     protected int cricketerId;
     @Transient 
     protected int teamId;
     @ManyToOne
     @JoinColumn(name = "team_id")
     protected Team team;
     protected String cricketerName;
     protected int age;
     protected String nationality;
     protected int experience;
     protected String role;
     protected  int totalRuns;
     protected int totalWickets; 

     public Cricketer(){

     }

     public Cricketer(int cricketerId, int teamId, String cricketerName, int age, String nationality, int experience,
            String role, int totalRuns, int totalWickets) {
        this.cricketerId = cricketerId;
        this.team = new Team();
        this.team.setTeamId(teamId);
        this.cricketerName = cricketerName;
        this.age = age;
        this.nationality = nationality;
        this.experience = experience;
        this.role = role;
        this.totalRuns = totalRuns;
        this.totalWickets =totalWickets;
    }

    public int getTeamId() {
    return team == null ? 0 : team.getTeamId();
    }

    public void setTeamId(int teamId) {
    if (team == null) {
        team = new Team();
    }
    team.setTeamId(teamId);
    }

     public int getCricketerId() {
         return cricketerId;
     }

     public void setCricketerId(int cricketerId) {
         this.cricketerId = cricketerId;
     }

     public Team getTeam() {
         return team;
     }

     public void setTeamId(Team team) {
         this.team = team;
     }

     public String getCricketerName() {
         return cricketerName;
     }

     public void setCricketerName(String cricketerName) {
         this.cricketerName = cricketerName;
     }

     public int getAge() {
         return age;
     }

     public void setAge(int age) {
         this.age = age;
     }

     public String getNationality() {
         return nationality;
     }

     public void setNationality(String nationality) {
         this.nationality = nationality;
     }

     public int getExperience() {
         return experience;
     }

     public void setExperience(int experience) {
         this.experience = experience;
     }

     public String getRole() {
         return role;
     }

     public void setRole(String role) {
         this.role = role;
     }

     public int getTotalRuns() {
         return totalRuns;
     }

     public void setTotalRuns(int totalRuns) {
         this.totalRuns = totalRuns;
     }

     public int getTotalWickets() {
         return totalWickets;
     }

     public void setTotalWickets(int totalWickets) {
         this.totalWickets = totalWickets;
     }

     @Override
     public int compareTo(Cricketer o) {
        // TODO Auto-generated method stub
        return Integer.compare(this.experience, o.experience);
     }

     public void setTeam(Team team) {
         this.team = team;
     }
    
     
}