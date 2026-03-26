package com.example;

public class MyJavaApp {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Hello, Jenkins CI/CD with Java!");
        
        int a = 10;
        int b = 20;
        int sum = a + b;

        System.out.println("Sum: " + sum);

        // KEEP APPLICATION RUNNING
        while (true) {
            Thread.sleep(10000);
            System.out.println("App is running...");
        }
    }
}