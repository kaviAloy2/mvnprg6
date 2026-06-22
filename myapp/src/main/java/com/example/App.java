package com.example;

public class App 
{
    public int add(int a,int b){
    	return 2 + 3;
    }

    public static void main( String[] args )
    {
    	App app=new App();
    	int result=app.add(2,3);
    	System.out.println("2 + 3 =" +result);
        System.out.println( "Application Executed Successfully" );
    }
}
