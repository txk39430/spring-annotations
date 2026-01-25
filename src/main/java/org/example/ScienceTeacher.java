package org.example;

import org.springframework.stereotype.Component;

@Component
public class ScienceTeacher implements  Teacher{
    @Override
    public void teacher() {
        System.out.println("Science Teacher");
    }
}
