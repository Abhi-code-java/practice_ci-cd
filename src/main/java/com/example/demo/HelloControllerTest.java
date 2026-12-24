package com.example.demo;



import org.junit.Test;

import static org.junit.Assert.assertEquals;


class HelloControllerTest {

    @Test
    void shouldReturnHelloMessage() {

        MyController controller = new MyController();

        String result = String.valueOf(controller.getRequest());

        assertEquals("Hello CI/CD Pipeline", result);
    }
}