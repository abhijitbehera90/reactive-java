package com.com.test;

import org.reactivestreams.Subscription;
import reactor.core.Disposable;
import reactor.core.publisher.Flux;

import java.io.IOException;

public class Exercise5 {

    public static void main(String[] args) throws IOException {

        // Use ReactiveSources.intNumberFlux() and ReactiveSources.userMono()
        Disposable disposable = ReactiveSources.intNumbersFlux()
                .subscribe(
                        number -> System.out.println(number),
                        err -> System.out.println("Error: " + err),
                        () -> System.out.println("Done")
                );

        // Subscribe to a flux using the error and completion hooks
        // TODO: Write code here

        // Subscribe to a flux using an implementation of BaseSubscriber
        // TODO: Write code here
        ReactiveSources.intNumbersFlux().subscribe(new MySubscriber<>());

        System.out.println("Press a key to end");
        System.in.read();
    }

    static class MySubscriber<T> extends reactor.core.publisher.BaseSubscriber<T> {
        @Override
        protected void hookOnSubscribe(Subscription subscription) {
            System.out.println("Subscribed happened");
            request(3); // Request the first item
        }

        @Override
        protected void hookOnNext(T value) {
            System.out.println("Received: " + value);
            request(2); // Request the next item
        }


    }

}