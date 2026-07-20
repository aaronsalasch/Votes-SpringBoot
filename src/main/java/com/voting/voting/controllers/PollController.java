package com.voting.voting.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.voting.voting.model.Poll;
import com.voting.voting.model.Vote;
import com.voting.voting.services.services.PollService;

@RestController
@RequestMapping("api/polls")
@CrossOrigin(origins = {"http://127.0.0.1:4200", "http://127.0.0.1:5500"})
public class PollController {

    @Autowired
    private PollService pollService;

    @PostMapping
    public Poll create(@RequestBody Poll poll){
        return pollService.save(new Poll(poll.getQuestion(), poll.getOptions()));
    }

    @GetMapping
    public List<Poll> findAll(){
        return pollService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Poll> findById(@PathVariable Long id){
        Optional<Poll> optionalPoll = pollService.findById(id);
        
        return optionalPoll
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/vote")
    public void vote(@RequestBody Vote vote){
        pollService.vote(vote.getPollId(), vote.getOptionIndex());
    }
}