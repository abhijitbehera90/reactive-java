package com.com.test;

import java.io.IOException;

public class Exercise4 {

    public static void main(String[] args) throws IOException {

        // Use ReactiveSources.intNumberMono()
        var intNumberMono = ReactiveSources.intNumberMono();
        // Print the value from intNumberMono when it emits
        // TODO: Write code here
        intNumberMono.subscribe(System.out::println);
        // Get the value from the Mono into an integer variable
        // TODO: Write code here
        User [] users = new User[1];
        ReactiveSources.userMono().subscribe( user-> users[0]= user);
        System.out.println("Press a key to end"+users[0]);
        System.in.read();
    }

}