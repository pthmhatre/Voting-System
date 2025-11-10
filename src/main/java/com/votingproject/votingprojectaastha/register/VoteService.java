package com.votingproject.votingprojectaastha.register;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;

@Service
public class VoteService {

    @Autowired
    private VoteRepository voteRepository;

    public void incrementVote(String level) {
        Vote vote = voteRepository.findByLevel(level).orElse(new Vote(level, 0));
        vote.setCount(vote.getCount() + 1);
        voteRepository.save(vote);
    }

    public int getVotes(String level) {
        return voteRepository.findByLevel(level).map(Vote::getCount).orElse(0);
    }

    @PostConstruct
    public void initializeVotes() {
        createVoteIfNotExists("Level1");
        createVoteIfNotExists("Level2");
        createVoteIfNotExists("Level3");
        createVoteIfNotExists("Level4");
        createVoteIfNotExists("Level5");
        createVoteIfNotExists("Level6");
    }

    private void createVoteIfNotExists(String level) {
        if (voteRepository.findByLevel(level).isEmpty()) {
            voteRepository.save(new Vote(level, 0));
        }
    }
}
