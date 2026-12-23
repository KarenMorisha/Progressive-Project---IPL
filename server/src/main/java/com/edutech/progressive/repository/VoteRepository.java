package com.edutech.progressive.repository;
 
import org.springframework.data.jpa.repository.JpaRepository;
 
import com.edutech.progressive.entity.Vote;
 
public interface VoteRepository extends JpaRepository<Vote,Integer>{
    public Long countByCategory(String category);
    public void deleteByTeam_TeamId(int teamId);
    public void deleteByCricketer_CricketerId(int cricketerId);
}