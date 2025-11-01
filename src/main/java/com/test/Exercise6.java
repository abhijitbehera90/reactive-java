package com.com.test;

import java.io.IOException;
import java.time.Duration;

public class Exercise6 {


    public static void main(String[] args) throws IOException {

        // Use ReactiveSources.unresponsiveFlux() and ReactiveSources.unresponsiveMono()
        var unresponsiveFlux = ReactiveSources.unresponsiveFlux();
        var unresponsiveMono = ReactiveSources.unresponsiveMono();

        // Get the value from the Mono into a String variable but give up after 5 seconds
        // TODO: Write code here
        String value = unresponsiveMono.block(Duration.ofSeconds(5));
        System.out.println("Mono value: " + value);

        // Get the value from unresponsiveFlux into a String list but give up after 5 seconds
        // Come back and do this when you've learnt about operators!
        // TODO: Write code here

        System.out.println("Press a key to end");
        System.in.read();
    }

}