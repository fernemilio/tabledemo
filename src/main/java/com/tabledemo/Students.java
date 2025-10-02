package com.tabledemo;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Students {

    private final IntegerProperty studentid;
    private final StringProperty name;
    private final IntegerProperty semester;

    public Students(int studentid, String name, int semester) {
        this.studentid = new SimpleIntegerProperty(studentid);
        this.name = new SimpleStringProperty(name);
        this.semester = new SimpleIntegerProperty(semester);
    }

    public IntegerProperty studentidProperty(){
        return studentid;
    }
    
    public IntegerProperty semesterProperty(){
        return semester;
    }

    public StringProperty nameProperty(){
        return name;
    }

    public int getStudentid(){
        return studentid.get();
    }

    public int getSemester(){
        return semester.get();
    }

    public String getName(){
        return name.get();
    }

    public void setStudentid(int studentid){
        this.studentid.set(studentid); 
    }

    public void setName(String name){
        this.name.set(name);
    }

    public void setSemester(int semester){
        this.semester.set(semester);
    }

    



}
