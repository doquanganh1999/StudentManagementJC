package com.github;

import java.util.ArrayList;

public class Student {
    private String name;
    private ArrayList<Course> courseList;
    public Student(String name) {
        this.name = name;
        courseList = new ArrayList<>();
    }
    public Student(String name, ArrayList<Course> courseList) {
        this.name = name;
        this.courseList = courseList;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public ArrayList<Course> getCourseList() {
        return courseList;
    }
    public void setCourseList(ArrayList<Course> courseList) {
        this.courseList = courseList;
    }
        
    public double getGPA(){
        int earnedCredits = 0;
        int total = 0;
        for (Course course : courseList) {
            total += (course.getCreditCount()*course.getCourseGrade());
            earnedCredits += course.getCreditCount();
        }
        return total/earnedCredits;
    }

    public void informationBasic(){
        System.out.println("Sinh vien "+ name);
        System.out.println("GPA: " + getGPA());
    }
}
