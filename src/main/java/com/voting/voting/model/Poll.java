package com.voting.voting.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Data
public class Poll {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String question;
    
    @ElementCollection
    private List<OptionVote> options = new ArrayList<>();

    public Poll(String question, List<OptionVote> options) {
        this.question = question;
        this.options = options;
    }

    public Poll() {
    }

    // @ElementCollection
    // private List<Long> votes = new ArrayList<>();
}