package com.example.madfinalexam;

public class SubjectModel {

    private String subjectName;
    private String credit;
    private String grade;

    public SubjectModel() {
    }

    public SubjectModel(String subjectName, String credit, String grade) {
        this.subjectName = subjectName;
        this.credit = credit;
        this.grade = grade;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }

    public String getCredit() {
        return credit;
    }

    public void setCredit(String credit) {
        this.credit = credit;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }
}