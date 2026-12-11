package com.github;

import java.util.ArrayList;

public class ScoreList {
    ArrayList<Score> list;

    public ScoreList() {
        list = new ArrayList<>();
    }

    public ScoreList(ArrayList<Score> list) {
        this.list = list;
    }
    
    public boolean addNormal(Score score){
        if(!score.getType().equals("Normal")) return false;
        list.add(score);
        return true;
    }

    public boolean addMidSemester(Score score){
        if(!score.getType().equals("MidSemester")) return false;
        list.add(score);
        return true;
    }

    public boolean addEndSemester(Score score){
        if(!score.getType().equals("EndSemester")) return false;
        list.add(score);
        return true;
    }

    public boolean addEndYear(Score score){
        if(!score.getType().equals("EndYear")) return false;
        list.add(score);
        return true;
    }
}
