package com.github;

public class Score {
    private String type;
    private int score;
    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }
    public int getScore() {
        return score;
    }
    public void setScore(int score) {
        this.score = score;
    }
    public Score(String type, int score) {
        this.type = type;
        this.score = score;
    }
}
