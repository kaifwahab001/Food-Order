package com.example.onlinefoorordersystem.foodorder;

import com.example.onlinefoorordersystem.foodorder.example.MytestService;
import org.junit.jupiter.api.Test;
import org.junit.platform.commons.annotation.Testable;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class MyTeset  {

    @Test
    public void  mytest(){
        MytestService test = new MytestService();

        assertEquals(5, test.sum(2,3));





    }


    @Test
    public void hello(){
        System.out.println("hello");
    }

}
