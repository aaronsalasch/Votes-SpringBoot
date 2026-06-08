package com.voting.voting.services.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
}