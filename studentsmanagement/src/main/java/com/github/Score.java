package com.github;

public class Score {
    private String type;
    private double score;
    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }
    public double getScore() {
        return score;
    }
    public void setScore(double score) {
        this.score = score;
    }
    public Score(String type, double score) {
        this.type = type;
        this.score = score;
    }
}
