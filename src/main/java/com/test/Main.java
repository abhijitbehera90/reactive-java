package com.com.test;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("Hello and welcome!");
        Flux.just(1, 2, 0, 3)
                .map(i -> 10 / i) // Will throw ArithmeticException for 0
                .onErrorResume(NullPointerException.class, ex -> Mono.just(20))
                .subscribe(
                        System.out::println,
                        err -> System.out.println("Error: " + err),
                        () -> System.out.println("Done"));

        //print all numbers in the intNumbers
    }
}