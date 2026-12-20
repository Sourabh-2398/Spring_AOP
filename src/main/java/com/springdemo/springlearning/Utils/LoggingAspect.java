package com.springdemo.springlearning.Utils;

// Aspect class
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    // 1. execution: matches method execution
    @Before("execution(* com.springdemo.springlearning.Services.MyService.doSomething(..))")
    public void beforeExecution() {
        System.out.println("Before doSomething execution");
    }

    // 2. within: matches all methods in a class
    @Before("within(com.springdemo.springlearning.Services.MyService)")
    public void beforeWithin() {
        System.out.println("Within MyService");
    }

    // 3. @within: matches beans/classes annotated with @Service
    @Before("@within(org.springframework.stereotype.Service)")
    public void beforeAtWithin() {
        System.out.println("@Within Service class");
    }

    // 6. Safe args advice
    @Before("args(name, value)")
    public void beforeArgs(String name, int value) {
        System.out.println("Method with (String, int) args: " + name + ", " + value);
    }

    // 7. target: matches beans of a certain type
    @Before("target(com.springdemo.springlearning.Services.MyService)")
    public void beforeTarget() {
        System.out.println("Target is MyService");
    }

    // 8. Combining two pointcuts: execution AND @annotation
    @Before(
            "execution(* com.springdemo.springlearning.Services.MyService.*(..)) &&"
                + " @annotation(java.lang.Deprecated)")
    public void beforeCombined() {
        System.out.println("Combined: execution and @annotation");
    }
}
