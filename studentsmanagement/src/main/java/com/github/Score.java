package com.github;

import java.util.Scanner;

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

    public void input(String type) {
        Scanner sc = new Scanner(System.in);
        if (!type.equals("Attendance") && !type.equals("MidCourse") && !type.equals("EndCourse"))
            return;
        this.type = type;
        score = sc.nextDouble();
        System.out.flush();
        sc.nextLine();
    }

    public void information() {
        switch (type) {
            case "Attendance":
                System.out.println("Chuyen can: " + score);
                break;
            case "MidCourse":
                System.out.println("Giua ki: " + score);
                break;
            case "EndCourse":
                System.out.println("Ket thuc hoc phan: " + score);
                break;
            default:
                System.out.println("Loai diem khong hop le!");
                break;
        }
    }
}
