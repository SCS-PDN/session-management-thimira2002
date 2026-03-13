

package com.course;

public class Course {

    private int courseId;
    private String courseName;
    private String instructor;

    public Course(int id, String name, String instructor){
        this.courseId = id;
        this.courseName = name;
        this.instructor = instructor;
    }

    public int getCourseId(){ return courseId; }
    public String getCourseName(){ return courseName; }
    public String getInstructor(){ return instructor; }
}