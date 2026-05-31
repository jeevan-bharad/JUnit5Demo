package com.jj.service;

import org.junit.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.function.Executable;

import java.util.Date;

public class CalculatorServiceTest {

    @BeforeEach
    public void init() {
        System.out.println("before All testcases started at " + new Date());
    }

    @BeforeEach
    public  void beforeeach()
    {
        System.out.println("Before each test case ");
    }

    //@Test(timeout = 2000)
    @Test()
    @DisplayName("DEMOTEST")
    public void productTest() throws InterruptedException {
        int result = CalculatorService.product(10, 10);
        int expected = 100;
       // Thread.sleep(3000);
        Assertions.assertEquals(expected, result);
        Assertions.assertThrows(RuntimeException.class, ()->{

            throw new RuntimeException("This is for testing purpose");

        });

    }

    @Test
    public void sumTest() {
        int sum = CalculatorService.sum(1, 2, 3, 4);
        Assertions.assertEquals(10, sum);
    }

    @AfterEach
    public  void AfterEach()
    {
        System.out.println("After each test case ");
    }
    @AfterAll
    public static void cleanup() {
        System.out.println("After all testcases started at " + new Date());
        //System.out.println("After allclass testcases started at " + System.currentTimeMillis());
    }
}
