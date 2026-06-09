package com.voting.voting.services.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.voting.voting.model.OptionVote;
import com.voting.voting.model.Poll;
import com.voting.voting.repositories.PollRepository;

@Service
public class PollService {

    @Autowired
    private PollRepository pollRepository;

    public Poll save(Poll poll){
        return pollRepository.save(poll);
    }

    public List<Poll> findAll(){
        return pollRepository.findAll();
    }
    
    public Optional<Poll> findById(Long id){
        return pollRepository.findById(id);
    }

    public void vote(Long pollId, int optionIndex){
        Optional<Poll> optionalPoll = pollRepository.findById(pollId);
        
        if(optionalPoll.isPresent()){
            Poll poll = optionalPoll.get();
            List<OptionVote> options = poll.getOptions();

            if(optionIndex < 0 || optionIndex >= options.size()){
                throw new IllegalArgumentException("Invalid option index");
            }

            OptionVote selectedOption = options.get(optionIndex);
            selectedOption.setVoteCount(selectedOption.getVoteCount() + 1);

            pollRepository.save(poll);
        }
    }
}