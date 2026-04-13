package clyderide;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class Driver {

    private String name;
    private int age;
    private int complaints;

    public double experienceScore() {
        double score = 1.0;

        if(age < 25){
            score *= 0.6;
        }

        if(age >= 75){
            score *= 0.8;
        }

        score -= complaints * 0.2;

        if(score < 0){
            score = 0;
        }

        return score;

    }
}

