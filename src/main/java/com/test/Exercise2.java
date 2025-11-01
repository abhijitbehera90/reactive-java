package com.com.test;

import reactor.core.publisher.Flux;

import java.io.IOException;

public class Exercise2 {

    public static void main(String[] args) throws IOException {

        // Use com.com.test.ReactiveSources.intNumbersFlux() and com.com.test.ReactiveSources.userFlux()
        Flux<Integer> numbers= ReactiveSources.intNumbersFlux();
        Flux<User> users= ReactiveSources.userFlux();
        // Print all numbers in the com.com.test.ReactiveSources.intNumbersFlux stream
        numbers= numbers.map(i -> i+2).mergeWith(numbers);
        numbers.subscribe(e->  System.out.println("Another Number " +e));
        // TODO: Write code here

        // Print all users in the com.com.test.ReactiveSources.userFlux stream
        // TODO: Write code here
        //users.subscribe(System.out::println);
        System.out.println("Press a key to end");
        System.in.read();

    }

}