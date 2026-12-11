package com.github;

public class Course {
    private String name;
    private int creditCount;
    private ScoreList scoreList;
    
    public Course() {
        name = "Unknown";
        scoreList = new ScoreList();
    }
    public Course(String name) {
        this.name = name;
        scoreList = new ScoreList();
    }
    public Course(String name, ScoreList scoreList) {
        this.name = name;
        this.scoreList = scoreList;
    }
    
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public ScoreList getScoreList() {
        return scoreList;
    }
    public void setScoreList(ScoreList scoreList) {
        this.scoreList = scoreList;
    }
    public int getCreditCount() {
        return creditCount;
    }
    public void setCreditCount(int creditCount) {
        this.creditCount = creditCount;
    }

    public double getCourseGrade(){
        double sum = 0.0;
        for (Score score : scoreList.getList()) {
            sum += score.getScore();
        }
        return sum/scoreList.getList().size();
    }
}
