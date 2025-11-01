package com.com.test;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.publisher.SignalType;

import java.io.IOException;

public class Exercise8 {


    public static void main(String[] args) throws IOException {

        // Use ReactiveSources.intNumbersFluxWithException()
        var intNumbersFluxWithException = ReactiveSources.intNumbersFluxWithException();


        // Print values from intNumbersFluxWithException and print a message when error happens
        // TODO: Write code here
     /*   intNumbersFluxWithException.log().subscribe(System.out::println,
                err -> System.out.println("Error happened: " + err.getMessage()));*/

        // Print values from intNumbersFluxWithException and continue on errors
        // TODO: Write code here
       /* intNumbersFluxWithException
                .onErrorContinue((err, obj) -> System.out.println("Error happened on " + obj + ": " + err.getMessage()))
                .subscribe(System.out::println);*/

        // Print values from intNumbersFluxWithException and when errors
        // happen, replace with a fallback sequence of -1 and -2
        // TODO: Write code here
        intNumbersFluxWithException
                .onErrorResume(err -> {
                    System.out.println("Error happened: " + err.getMessage() + ", switching to fallback sequence");
                    return Mono.just(-1);
                })
                .doFinally(signalType ->
                {
                    if (signalType == SignalType.ON_ERROR) {
                        System.out.println("Switching to fallback sequence -2");
                        Flux.just(-2).subscribe(System.out::println);
                    }
                    if(signalType == SignalType.ON_COMPLETE) {
                        System.out.println("Completed without errors");
                    }
                })
                .subscribe(System.out::println);

        System.out.println("Press a key to end");
        System.in.read();
    }

}