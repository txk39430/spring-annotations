package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class College {
    @Value("${college.Name}")
    private String collegeName;
    @Autowired
    private Principle principle;
    @Autowired
    @Qualifier("scienceTeacher")
    private Teacher teacher;
/*
    public void setTeacher(Teacher teacher) {
        this.teacher = teacher;
    }

    public void setPrinciple(Principle principle) {
        this.principle = principle;
    }
*/
    public  void  test(){
        System.out.println("Testing");
        principle.principleDemo();
        teacher.teacher();
        System.out.println("clg name "+collegeName);
    }

}
