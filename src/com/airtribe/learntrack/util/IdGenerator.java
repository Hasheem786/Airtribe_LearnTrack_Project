package com.airtribe.learntrack.util;

public class IdGenerator {

    private static int studentIdCounter = 101;
    private static int courseIdCounter = 501;

    public static int getNextStudentId() {
        return studentIdCounter++;
    }

    public static int getNextCourseId() {
        return courseIdCounter++;
    }
}
