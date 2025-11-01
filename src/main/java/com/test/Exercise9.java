package com.com.test;

import java.io.IOException;

public class Exercise9 {


    public static void main(String[] args) throws IOException {

        // Use ReactiveSources.intNumbersFlux()
        var intNumbersFlux = ReactiveSources.intNumbersFlux();

        // Print size of intNumbersFlux after the last item returns
        // TODO: Write code here
        intNumbersFlux.count().subscribe(count -> System.out.println("Size: " + count));

        // Collect all items of intNumbersFlux into a single list and print it
        // TODO: Write code here
        intNumbersFlux.collectList().subscribe(list -> System.out.println("List: " + list));

        // Transform to a sequence of sums of adjacent two numbers
        // TODO: Write code here
        intNumbersFlux.buffer(2).map(list -> list.stream().mapToInt(Integer::intValue).sum())
                .subscribe(sum -> System.out.println("Sum of adjacent numbers: " + sum));

        System.out.println("Press a key to end");
        System.in.read();
    }

}