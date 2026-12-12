package com.github;

import java.util.ArrayList;

public class ScoreList implements IInOut {
    private ArrayList<Score> list;

    public ScoreList() {
        list = new ArrayList<>();
    }

    public boolean addAttendance(Score score) {
        if (!score.getType().equals("Attendance"))
            return false;
        list.add(score);
        return true;
    }

    public boolean addMidCourse(Score score) {
        if (!score.getType().equals("MidCourse"))
            return false;
        list.add(score);
        return true;
    }

    public boolean addEndCourse(Score score) {
        if (!score.getType().equals("EndCourse"))
            return false;
        list.add(score);
        return true;
    }

    public double getAttendance() {
        return list.get(0).getScore();
    }

    public double getMidCourse() {
        return list.get(1).getScore();
    }

    public double getEndCourse() {
        return list.get(2).getScore();
    }

    public ArrayList<Score> getList() {
        return list;
    }

    public void setList(ArrayList<Score> list) {
        this.list = list;
    }

    @Override
    public void input() {
        Score attendanceScore = new Score();
        System.out.println("Nhap diem chuyen can: ");
        attendanceScore.input("Attendance");
        Score midCourseScore = new Score();
        System.out.println("Nhap diem giua ky: ");
        midCourseScore.input("MidCourse");
        System.out.println("Nhap diem ket thuc hoc phan: ");
        Score endCourseScore = new Score();
        endCourseScore.input("EndCourse");
        addAttendance(attendanceScore);
        addMidCourse(midCourseScore);
        addEndCourse(endCourseScore);
    }

    @Override
    public void information() {
        for (Score score : list) {
            score.information();
        }
    }
}
