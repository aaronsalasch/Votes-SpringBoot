package com.voting.voting.model;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Data
@NoArgsConstructor
public class Vote {
    private Long pollId;
    private int optionIndex;
}