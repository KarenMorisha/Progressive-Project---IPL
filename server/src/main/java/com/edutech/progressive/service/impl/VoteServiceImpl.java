package com.edutech.progressive.service.impl;
 
import java.util.HashMap;
import java.util.List;
import java.util.Map;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
 
import com.edutech.progressive.entity.Vote;
import com.edutech.progressive.repository.VoteRepository;
import com.edutech.progressive.service.VoteService;
 
@Service
public class VoteServiceImpl  implements VoteService{
    @Autowired 
    private VoteRepository voteRepository;
    @Override
    public List<Vote> getAllVotes() {
        return voteRepository.findAll();
    }
 
    @Override
    public int createVote(Vote vote) {
         voteRepository.save(vote);
         return vote.getVoteId();
    }
 
    @Override
    public Map<String, Long> getVotesCountOfAllCategories() {
        Map<String,Long> map=new HashMap<>();
        List<Vote> list=getAllVotes();
        for(Vote v:list){
            map.put(v.getCategory(),map.getOrDefault(v.getCategory(), (long) 0)+1);
        }
        return map;
    }
}