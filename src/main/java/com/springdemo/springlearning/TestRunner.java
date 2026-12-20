package com.springdemo.springlearning;

import com.springdemo.springlearning.Services.MyService;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class TestRunner implements CommandLineRunner {

    private final MyService myService;

    public TestRunner(MyService myService) {
        this.myService = myService;
    }

    @Override
    public void run(String... args) {
        myService.doSomething();
        myService.doAnotherThing();
        myService.oldMethod();
        myService.methodWithArgs("testName", 42);
    }
}
