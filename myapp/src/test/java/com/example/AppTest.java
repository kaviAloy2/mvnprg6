package com.example;

import org.junit.Test;
public class AppTest 
{
    @Test
    public void testApp()
    {
        App app=new App();
        int result=app.add(2,3);
        System.out.println("Running time: 2 + 3 ="+result);
    }
}
