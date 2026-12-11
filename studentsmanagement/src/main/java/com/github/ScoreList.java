package com.github;

import java.util.ArrayList;

public class ScoreList {
    private ArrayList<Score> list;
    
    public ScoreList() {
        list = new ArrayList<>();
    }

    public boolean addAttendance(Score score){
        if(!score.getType().equals("Attendance")) return false;
        list.add(score);
        return true;
    }
    
    public boolean addMidCourse(Score score){
        if(!score.getType().equals("MidCourse")) return false;
        list.add(score);
        return true;
    }

    public boolean addEndCourse(Score score){
        if(!score.getType().equals("EndCourse")) return false;
        list.add(score);
        return true;
    }

    public double getAttendance(){
        double sum = 0.0;
        int cnt = 0;
        for (Score score : list) {
            if(score.getType().equals("Attendance")){
                sum += score.getScore();
            }
        }
        return sum/cnt;
    }

    public double getMidCourse(){
        double sum = 0.0;
        int cnt = 0;
        for (Score score : list) {
            if(score.getType().equals("MidCourse")){
                sum += score.getScore();
            }
        }
        return sum/cnt;
    }

    public double getEndCourse(){
        double sum = 0.0;
        int cnt = 0;
        for (Score score : list) {
            if(score.getType().equals("EndCourse")){
                sum += score.getScore();
            }
        }
        return sum/cnt;
    }

    public ArrayList<Score> getList() {
        return list;
    }

    public void setList(ArrayList<Score> list) {
        this.list = list;
    }
}
