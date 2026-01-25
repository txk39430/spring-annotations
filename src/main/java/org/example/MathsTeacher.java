package org.example;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class MathsTeacher implements Teacher{
    @Override
    public void teacher() {
        System.out.println("Maths teacher");
    }
}
