package com.github;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Students Management Java Core Programing");
        Scanner sc = new Scanner(System.in);
        System.out.println("So sinh vien:");
        int n = sc.nextInt();
        Student[] students = new Student[n];
        for (int i = 0; i < n; i++) {
            students[i] = new Student();
            students[i].input();
        }
        for (Student student : students) {
            student.information();
        }
    }
}