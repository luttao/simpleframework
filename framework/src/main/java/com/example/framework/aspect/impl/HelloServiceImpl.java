package com.example.framework.aspect.impl;

import com.example.framework.aspect.HelloService;
import com.example.framework.core.annotation.Service;

@Service
public class HelloServiceImpl implements HelloService {


    @Override
    public void sayHello() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Hello everybody");
    }

    @Override
    public void JustWantToThrowException() {
        throw  new RuntimeException("hello exception");
    }

    @Override
    public int test(int a, int b) {
        int c=a+b;
        return c;
    }
}
