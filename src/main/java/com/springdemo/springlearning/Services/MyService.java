package com.springdemo.springlearning.Services;

import org.springframework.stereotype.Service;

@Service
public class MyService {
    public void doSomething() {
        System.out.println("Doing something");
    }

    public void doAnotherThing() {
        System.out.println("Doing another thing");
    }

    @Deprecated
    public void oldMethod() {
        System.out.println("This is a deprecated method");
    }

    public void methodWithArgs(String name, int value) {
        System.out.println("Method with args: " + name + ", " + value);
    }
}
