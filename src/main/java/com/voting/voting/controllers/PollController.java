package com.voting.voting.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.voting.voting.model.Poll;
import com.voting.voting.services.services.PollService;

@RestController
@RequestMapping("api/polls")
public class PollController {

    @Autowired
    private PollService pollService;

    @PostMapping
    public Poll create(@RequestBody Poll poll){
        return pollService.save(poll);
    }

    @GetMapping
    public List<Poll> findAll(){
        return pollService.findAll();
    }
}