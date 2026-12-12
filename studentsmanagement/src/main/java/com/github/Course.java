package com.github;

import java.util.Scanner;

public class Course implements IInOut {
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

    public double getCourseGrade() {
        double sum = 0.0;
        for (Score score : scoreList.getList()) {
            sum += score.getScore();
        }
        return sum / scoreList.getList().size();
    }

    public double getCourseGrade4() {
        double score = Math.round(getCourseGrade() * 10) / 10;
        if (score < 4.0) {
            return 0.0;
        } else if (score < 5.0) {
            return 1.0;
        } else if (score < 5.5) {
            return 1.5;
        } else if (score < 6.5) {
            return 2.0;
        } else if (score < 7) {
            return 2.5;
        } else if (score < 8) {
            return 3.0;
        } else if (score < 8.5) {
            return 3.5;
        }
        return 4.0;
    }

    public String getCourseGradeLetter() {
        double score = Math.round(getCourseGrade() * 10) / 10;
        if (score < 4.0) {
            return "F";
        } else if (score < 5.0) {
            return "D";
        } else if (score < 5.5) {
            return "D+";
        } else if (score < 6.5) {
            return "C";
        } else if (score < 7) {
            return "C+";
        } else if (score < 8) {
            return "B";
        } else if (score < 8.5) {
            return "B+";
        } else if (score < 9.5) {
            return "A";
        }
        return "A+";
    }

    @Override
    public void input() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap ten mon:");
        name = sc.nextLine();
        System.out.println("Nhap so tin chi:");
        creditCount = sc.nextInt();
        System.out.println("Nhap danh sach diem:");
        scoreList.input();
    }

    @Override
    public void information() {
        System.out.println("Mon " + name);
        System.out.println("So tin chi: " + creditCount);
        scoreList.information();
        System.out.println("Diem trung binh mon (diem thang 10): " + getCourseGrade());
        System.out.println("Diem trung binh mon (diem thang 4): " + getCourseGrade4());
        System.out.println("Diem trung binh mon (diem chu): " + getCourseGradeLetter());
    }
}
