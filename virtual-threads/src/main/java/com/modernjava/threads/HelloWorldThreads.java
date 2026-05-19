package com.modernjava.threads;


import static com.modernjava.util.CommonUtil.sleep;

public class HelloWorldThreads {
    private static String result="";

    private static void hello(){
        sleep(500);
        result = result.concat("Hello");

    }
    private static void world(){
        sleep(600);
        result = result.concat("World");
    }

    public static void main(String[] args) throws InterruptedException {

        // We would like to get the output as "HelloWorld"

        Thread t1 = Thread.ofPlatform().name("t1").unstarted(HelloWorldThreads::hello);
        Thread t2 = Thread.ofPlatform().name("t2").unstarted(HelloWorldThreads::world);



        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("result->"+result);



    }
}
