package com.github;

import java.util.ArrayList;
import java.util.Scanner;

public class Student implements IInOut {
    private String name;
    private ArrayList<Course> courseList;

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

    public double getGPA() {
        int earnedCredits = 0;
        int total = 0;
        for (Course course : courseList) {
            total += (course.getCreditCount() * course.getCourseGrade4());
            earnedCredits += course.getCreditCount();
        }
        return total / earnedCredits;
    }

    public String degreeClassification() {
        double score = Math.round(getGPA() * 100) / 100;
        if (score < 2) {
            return "Yeu";
        } else if (score < 2.5) {
            return "Trung binh";
        } else if (score < 3.2) {
            return "Kha";
        } else if (score < 3.6) {
            return "Gio";
        }
        return "Xuat xac";
    }

    @Override
    public void input() {
        courseList = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap ten sinh vien: ");
        name = sc.nextLine();
        System.out.println("So luong mon hoc:");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            Course course = new Course();
            course.input();
            courseList.add(course);
        }
    }

    @Override
    public void information() {
        System.out.println("Sinh vien " + name);
        for (Course course : courseList) {
            course.information();
        }
        System.out.println("GPA: " + getGPA());
        System.out.println("Xep loai tot nghiep: " + degreeClassification());
    }

    public void informationBasic() {
        System.out.println("Sinh vien " + name);
        System.out.println("GPA: " + getGPA());
    }
}
