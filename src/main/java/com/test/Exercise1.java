package com.com.test;

public class Exercise1 {

    public static void main(String[] args) {

        // Use com.com.test.StreamSources.intNumbersStream() and com.com.test.StreamSources.userStream()

        // Print all numbers in the intNumbersStream stream
        // TODO: Write code here
        StreamSources.intNumbersStream().forEach(System.out::println);

        // Print numbers from intNumbersStream that are less than 5
        // TODO: Write code here
        StreamSources.intNumbersStream().filter(n -> n<5).forEach(System.out::println);
        // Print the second and third numbers in intNumbersStream that's greater than 5
        // TODO: Write code here
        StreamSources.intNumbersStream().filter(n -> n>5)
                .skip(1)
                .limit(2)
                .forEach(System.out::println);
        //  Print the first number in intNumbersStream that's greater than 5.
        //  If nothing is found, print -1
        // TODO: Write code here
        int x = StreamSources.intNumbersStream().filter(n -> n>5)
                .findFirst()
                .orElse(-1);
        System.out.println(x);
        // Print first names of all users in userStream
        // TODO: Write code here
     //   com.com.test.StreamSources.userStream().map(com.com.test.User::getFirstName).forEach(System.out::println);

        // Print first names in userStream for users that have IDs from number stream
        // TODO: Write code here
        StreamSources.userStream()
                .filter(u -> StreamSources.intNumbersStream().anyMatch(n -> n == u.getId()))
                .map(User::getFirstName)
                .forEach(System.out::println);
        var s = StreamSources.intNumbersStream();

               var s1 =  s.flatMap( id -> StreamSources.userStream()
                        .filter(u -> u.getId() == id));

                s1.forEach(value -> System.out.println(value));
    }

}